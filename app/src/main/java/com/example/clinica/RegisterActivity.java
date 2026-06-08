package com.example.clinica;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.clinica.database.DatabaseHelper;
import com.example.clinica.models.Usuario;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etNome = findViewById(R.id.etRegNome);
        EditText etCpf = findViewById(R.id.etRegCpf);
        EditText etTelefone = findViewById(R.id.etRegTelefone);
        EditText etEmail = findViewById(R.id.etRegEmail);
        EditText etSenha = findViewById(R.id.etRegSenha);
        EditText etConfSenha = findViewById(R.id.etRegConfSenha);
        Button btnConfirmar = findViewById(R.id.btnRegisterSubmit);

        btnConfirmar.setOnClickListener(v -> {
            String nome = etNome.getText().toString().trim();
            String cpf = etCpf.getText().toString().trim();
            String telefone = etTelefone.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String senha = etSenha.getText().toString().trim();
            String confSenha = etConfSenha.getText().toString().trim();

            // Validação básica de campos
            if (nome.isEmpty() || cpf.isEmpty() || telefone.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(RegisterActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Validação CPF deve ter exatamente 11 números
            if (!cpf.matches("\\d{11}")) {
                Toast.makeText(RegisterActivity.this, "CPF deve ter exatamente 11 números (apenas dígitos)", Toast.LENGTH_LONG).show();
                return;
            }

            // ✅ Validação Telefone deve conter apenas números
            if (!telefone.matches("\\d+")) {
                Toast.makeText(RegisterActivity.this, "Telefone deve conter apenas números", Toast.LENGTH_LONG).show();
                return;
            }

            if (!senha.equals(confSenha)) {
                Toast.makeText(RegisterActivity.this, "Senhas não coincidem", Toast.LENGTH_LONG).show();
                return;
            }

            // Cadastrar usuário data de nascimento
            Usuario novoUsuario = new Usuario(nome, email, senha, telefone, cpf, "2000-01-01");
            DatabaseHelper db = DatabaseHelper.getInstance(RegisterActivity.this);
            long id = db.cadastrarUsuario(novoUsuario);

            if (id > 0) {
                Toast.makeText(RegisterActivity.this, "Cadastro realizado! Faça o login.", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(RegisterActivity.this, "Este email já está em uso.", Toast.LENGTH_LONG).show();
            }
        });
    }
}