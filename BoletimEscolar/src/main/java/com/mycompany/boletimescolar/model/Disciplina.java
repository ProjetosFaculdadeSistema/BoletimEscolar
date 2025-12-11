package com.mycompany.boletimescolar.model;

public class Disciplina {

    private int id;
    private String nome;

    public Disciplina() {}

    public Disciplina(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
}
