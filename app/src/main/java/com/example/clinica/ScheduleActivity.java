package com.example.clinica;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.clinica.database.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ScheduleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        Spinner spProcedimento = findViewById(R.id.spinnerProcedimento);
        Spinner spDia = findViewById(R.id.spinnerDia);
        Spinner spHora = findViewById(R.id.spinnerHora);
        Button btnConfirm = findViewById(R.id.btnConfirmSchedule);

        // Dados de exemplo para os Spinners
        List<String> procedimentos = new ArrayList<>();
        procedimentos.add("Limpeza");
        procedimentos.add("Consulta");
        procedimentos.add("Restauração");
        ArrayAdapter<String> adapterProc = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, procedimentos);
        adapterProc.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spProcedimento.setAdapter(adapterProc);

        List<String> dias = new ArrayList<>();
        dias.add("10/08/2025");
        dias.add("11/08/2025");
        dias.add("12/08/2025");
        ArrayAdapter<String> adapterDias = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, dias);
        adapterDias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDia.setAdapter(adapterDias);

        List<String> horas = new ArrayList<>();
        horas.add("09:00");
        horas.add("10:00");
        horas.add("11:00");
        horas.add("14:00");
        horas.add("15:00");
        ArrayAdapter<String> adapterHoras = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, horas);
        adapterHoras.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spHora.setAdapter(adapterHoras);

        btnConfirm.setOnClickListener(v -> {
            // Recuperar o CPF do usuário logado
            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String cpf = prefs.getString("cpf", "");

            // ✅ Validar se o CPF tem exatamente 11 números
            if (!cpf.matches("\\d{11}")) {
                Toast.makeText(ScheduleActivity.this, "Usuário sem CPF válido (11 dígitos). Não é possível agendar.", Toast.LENGTH_LONG).show();
                return;
            }

            // Restante do código de agendamento
            long usuarioId = 1; // Substitua pelo ID real do usuário se necessário
            long procedimentoId = spProcedimento.getSelectedItemPosition() + 1;
            String data = spDia.getSelectedItem().toString();
            String hora = spHora.getSelectedItem().toString();

            DatabaseHelper db = DatabaseHelper.getInstance(ScheduleActivity.this);
            long resultado = db.criarAgendamento(usuarioId, procedimentoId, data, hora, "Sem observações");

            if (resultado > 0) {
                Toast.makeText(ScheduleActivity.this, "Agendamento realizado!", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(ScheduleActivity.this, "Erro ao agendar.", Toast.LENGTH_LONG).show();
            }
        });
    }
}