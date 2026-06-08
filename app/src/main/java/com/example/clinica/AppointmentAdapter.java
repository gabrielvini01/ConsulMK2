package com.example.clinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.clinica.models.Agendamento;

import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.ViewHolder> {

    private List<Agendamento> agendamentos;

    public AppointmentAdapter(List<Agendamento> agendamentos) {
        this.agendamentos = agendamentos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_appointment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Agendamento a = agendamentos.get(position);
        holder.tvData.setText("Data: " + a.getData());
        holder.tvHora.setText("Horário: " + a.getHoraInicio());
        holder.tvProcedimento.setText("Procedimento ID: " + a.getProcedimentoId());
    }

    @Override
    public int getItemCount() {
        return agendamentos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvData, tvHora, tvProcedimento;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvData = itemView.findViewById(R.id.tvDate);
            tvHora = itemView.findViewById(R.id.tvTime);
            tvProcedimento = itemView.findViewById(R.id.tvProcedure);
        }
    }
}