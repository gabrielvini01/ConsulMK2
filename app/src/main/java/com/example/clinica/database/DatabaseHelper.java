package com.example.clinica.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.clinica.models.Agendamento;
import com.example.clinica.models.Usuario;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "clinica.db";
    private static final int DATABASE_VERSION = 2; // ✅ Versão 2 para forçar recriação

    private static final String TABLE_USUARIOS = "usuarios";
    private static final String TABLE_AGENDAMENTOS = "agendamentos";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabela usuários
        String CREATE_USUARIOS = "CREATE TABLE " + TABLE_USUARIOS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT," +
                "email TEXT UNIQUE," +
                "senha_hash TEXT," +
                "salt TEXT," +
                "telefone TEXT," +
                "cpf TEXT," +
                "data_nascimento TEXT," +
                "is_admin INTEGER DEFAULT 0)";
        db.execSQL(CREATE_USUARIOS);

        // ✅ Tabela agendamentos (essencial)
        String CREATE_AGENDAMENTOS = "CREATE TABLE " + TABLE_AGENDAMENTOS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "usuario_id INTEGER," +
                "procedimento_id INTEGER," +
                "data TEXT," +
                "hora_inicio TEXT," +
                "observacoes TEXT)";
        db.execSQL(CREATE_AGENDAMENTOS);

        // Inserir administrador padrão
        String adminEmail = "admin@clinica.com";
        String adminSenha = "Admin123";
        String salt = gerarSalt();
        String hash = hashPassword(adminSenha, salt);
        ContentValues cv = new ContentValues();
        cv.put("nome", "Administrador");
        cv.put("email", adminEmail);
        cv.put("senha_hash", hash);
        cv.put("salt", salt);
        cv.put("is_admin", 1);
        db.insert(TABLE_USUARIOS, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_AGENDAMENTOS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
            onCreate(db);
        }
    }

    // ============================================================
    // MÉTODOS DE USUÁRIO
    // ============================================================

    public long cadastrarUsuario(Usuario u) {
        SQLiteDatabase db = this.getWritableDatabase();
        String salt = gerarSalt();
        String hash = hashPassword(u.getSenhaHash(), salt);
        ContentValues cv = new ContentValues();
        cv.put("nome", u.getNome());
        cv.put("email", u.getEmail());
        cv.put("senha_hash", hash);
        cv.put("salt", salt);
        cv.put("telefone", u.getTelefone());
        cv.put("cpf", u.getCpf());
        cv.put("data_nascimento", u.getDataNascimento());
        cv.put("is_admin", u.isAdmin() ? 1 : 0);
        return db.insert(TABLE_USUARIOS, null, cv);
    }

    public Usuario autenticarUsuario(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.query(TABLE_USUARIOS, null, "email = ?", new String[]{email}, null, null, null);
        if (c.moveToFirst()) {
            String salt = c.getString(c.getColumnIndex("salt"));
            String hashArmazenado = c.getString(c.getColumnIndex("senha_hash"));
            String tentativaHash = hashPassword(senha, salt);
            if (tentativaHash != null && tentativaHash.equals(hashArmazenado)) {
                Usuario u = new Usuario(
                        c.getString(c.getColumnIndex("nome")),
                        c.getString(c.getColumnIndex("email")),
                        hashArmazenado,
                        c.getString(c.getColumnIndex("telefone")),
                        c.getString(c.getColumnIndex("cpf")),
                        c.getString(c.getColumnIndex("data_nascimento"))
                );
                u.setId(c.getLong(c.getColumnIndex("id")));
                u.setAdmin(c.getInt(c.getColumnIndex("is_admin")) == 1);
                c.close();
                return u;
            }
        }
        c.close();
        return null;
    }

    // ============================================================
    // MÉTODOS DE AGENDAMENTO
    // ============================================================

    public long criarAgendamento(long usuarioId, long procedimentoId, String data, String horaInicio, String observacoes) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("usuario_id", usuarioId);
        cv.put("procedimento_id", procedimentoId);
        cv.put("data", data);
        cv.put("hora_inicio", horaInicio);
        cv.put("observacoes", observacoes != null ? observacoes : "");
        return db.insert(TABLE_AGENDAMENTOS, null, cv);
    }

    public List<Agendamento> listarAgendamentos(long usuarioId, boolean apenasDoUsuario) {
        List<Agendamento> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query;
        String[] args;

        if (apenasDoUsuario && usuarioId > 0) {
            query = "SELECT * FROM " + TABLE_AGENDAMENTOS + " WHERE usuario_id = ? ORDER BY data ASC, hora_inicio ASC";
            args = new String[]{String.valueOf(usuarioId)};
        } else {
            query = "SELECT * FROM " + TABLE_AGENDAMENTOS + " ORDER BY data ASC, hora_inicio ASC";
            args = null;
        }

        Cursor c = db.rawQuery(query, args);
        while (c.moveToNext()) {
            long id = c.getLong(c.getColumnIndex("id"));
            long uId = c.getLong(c.getColumnIndex("usuario_id"));
            long pId = c.getLong(c.getColumnIndex("procedimento_id"));
            String data = c.getString(c.getColumnIndex("data"));
            String horaInicio = c.getString(c.getColumnIndex("hora_inicio"));
            String obs = c.getString(c.getColumnIndex("observacoes"));

            Agendamento a = new Agendamento(uId, pId, data, horaInicio, obs);
            a.setId(id);
            lista.add(a);
        }
        c.close();
        return lista;
    }

    // ============================================================
    // MÉTODOS AUXILIARES
    // ============================================================

    private String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update((password + salt).getBytes());
            byte[] bytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String gerarSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        StringBuilder sb = new StringBuilder();
        for (byte b : salt) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}