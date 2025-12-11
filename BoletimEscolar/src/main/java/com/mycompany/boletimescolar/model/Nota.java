package com.mycompany.boletimescolar.model;

public class Nota {

    private int id;
    private int alunoId;
    private int disciplinaId;
    private int professorId;

    private Double nota1;
    private Double nota2;
    private Double nota3;
    private Double nota4;

    public Nota() {
    }

    public Nota(int id,
                int alunoId,
                int disciplinaId,
                int professorId,
                Double nota1,
                Double nota2,
                Double nota3,
                Double nota4) {
        this.id = id;
        this.alunoId = alunoId;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.nota4 = nota4;
    }

    public int getId() {
        return id;
    }

    public int getAlunoId() {
        return alunoId;
    }

    public int getDisciplinaId() {
        return disciplinaId;
    }

    public int getProfessorId() {
        return professorId;
    }

    public Double getNota1() {
        return nota1;
    }

    public Double getNota2() {
        return nota2;
    }

    public Double getNota3() {
        return nota3;
    }

    public Double getNota4() {
        return nota4;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAlunoId(int alunoId) {
        this.alunoId = alunoId;
    }

    public void setDisciplinaId(int disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public void setProfessorId(int professorId) {
        this.professorId = professorId;
    }

    public void setNota1(Double nota1) {
        this.nota1 = nota1;
    }

    public void setNota2(Double nota2) {
        this.nota2 = nota2;
    }

    public void setNota3(Double nota3) {
        this.nota3 = nota3;
    }

    public void setNota4(Double nota4) {
        this.nota4 = nota4;
    }
}
