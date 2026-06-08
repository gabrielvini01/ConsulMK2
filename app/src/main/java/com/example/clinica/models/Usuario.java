package com.example.clinica.models;

public class Usuario {
    private long id;
    private String nome;
    private String email;
    private String senhaHash;
    private String telefone;
    private String cpf;
    private String dataNascimento;
    private boolean isAdmin;

    public Usuario(String nome, String email, String senhaHash, String telefone, String cpf, String dataNascimento) {
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
        this.telefone = telefone;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.isAdmin = false;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenhaHash() { return senhaHash; }
    public String getTelefone() { return telefone; }
    public String getCpf() { return cpf; }
    public String getDataNascimento() { return dataNascimento; }
    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean isAdmin) { this.isAdmin = isAdmin; }
}