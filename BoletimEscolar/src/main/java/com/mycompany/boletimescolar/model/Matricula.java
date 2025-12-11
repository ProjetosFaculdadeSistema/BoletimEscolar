package com.mycompany.boletimescolar.model;

public class Matricula {

    private int id;
    private int alunoId;
    private int turmaId;

    public Matricula() {}

    public Matricula(int id, int alunoId, int turmaId) {
        this.id = id;
        this.alunoId = alunoId;
        this.turmaId = turmaId;
    }

    public int getId() { return id; }
    public int getAlunoId() { return alunoId; }
    public int getTurmaId() { return turmaId; }

    public void setId(int id) { this.id = id; }
    public void setAlunoId(int alunoId) { this.alunoId = alunoId; }
    public void setTurmaId(int turmaId) { this.turmaId = turmaId; }
}
