package com.example.clinica;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSchedule = findViewById(R.id.btnSchedule);
        Button btnMyAppointments = findViewById(R.id.btnMyAppointments);

        btnSchedule.setOnClickListener(v -> {
            startActivity(new Intent(this, ScheduleActivity.class));
        });

        btnMyAppointments.setOnClickListener(v -> {
            startActivity(new Intent(this, AppointmentsActivity.class));
        });
    }
}