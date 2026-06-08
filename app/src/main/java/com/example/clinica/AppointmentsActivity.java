package com.example.clinica;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clinica.database.DatabaseHelper;
import com.example.clinica.models.Agendamento;

import java.util.List;

public class AppointmentsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointments);

        RecyclerView rv = findViewById(R.id.rvAppointments);
        rv.setLayoutManager(new LinearLayoutManager(this));

        DatabaseHelper db = DatabaseHelper.getInstance(this);

        // Lógica para listar agendamentos (admin ou usuário)
        boolean isAdmin = true; // Substitua pela lógica real
        List<Agendamento> lista;
        if (isAdmin) {
            lista = db.listarAgendamentos(0, false); // Todos os agendamentos
        } else {
            lista = db.listarAgendamentos(1, true);  // Apenas do usuário logado (ID 1 como exemplo)
        }

        // Usa o adaptador importado
        AppointmentAdapter adapter = new AppointmentAdapter(lista);
        rv.setAdapter(adapter);
    }
}