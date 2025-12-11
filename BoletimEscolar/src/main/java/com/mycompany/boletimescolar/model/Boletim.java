package com.mycompany.boletimescolar.model;

public class Boletim {

    private String disciplina;
    private double nota;

    public Boletim() {}

    public Boletim(String disciplina, double nota) {
        this.disciplina = disciplina;
        this.nota = nota;
    }

    public String getDisciplina() { return disciplina; }
    public double getNota() { return nota; }

    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }
    public void setNota(double nota) { this.nota = nota; }
}
