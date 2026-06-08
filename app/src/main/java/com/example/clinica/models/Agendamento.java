package com.example.clinica.models;

public class Agendamento {
    private long id;
    private long usuarioId;
    private long procedimentoId;
    private String data;
    private String horaInicio;
    private String observacoes;

    // Construtor completo
    public Agendamento(long usuarioId, long procedimentoId, String data, String horaInicio, String observacoes) {
        this.usuarioId = usuarioId;
        this.procedimentoId = procedimentoId;
        this.data = data;
        this.horaInicio = horaInicio;
        this.observacoes = observacoes;
    }

    // Getters e Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public long getProcedimentoId() {
        return procedimentoId;
    }

    public void setProcedimentoId(long procedimentoId) {
        this.procedimentoId = procedimentoId;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
