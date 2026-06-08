package com.example.clinica;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.clinica.database.DatabaseHelper;
import com.example.clinica.models.Usuario;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etEmail = findViewById(R.id.etLoginEmail);
        EditText etSenha = findViewById(R.id.etLoginPassword);
        Button btnEntrar = findViewById(R.id.btnLogin);
        TextView tvCadastrar = findViewById(R.id.tvLinkRegister);

        btnEntrar.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String senha = etSenha.getText().toString().trim();

            DatabaseHelper db = DatabaseHelper.getInstance(LoginActivity.this);
            Usuario usuario = db.autenticarUsuario(email, senha);

            if (usuario != null) {
                // ✅ Salvar CPF do usuário logado para usar no agendamento
                SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("cpf", usuario.getCpf());
                editor.apply();

                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Email ou senha incorretos", Toast.LENGTH_SHORT).show();
            }
        });

        tvCadastrar.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }
}