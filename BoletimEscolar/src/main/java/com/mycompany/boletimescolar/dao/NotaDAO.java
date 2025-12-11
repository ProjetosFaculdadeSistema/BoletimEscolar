package com.mycompany.boletimescolar.dao;

import com.mycompany.boletimescolar.database.Conexao;
import com.mycompany.boletimescolar.model.Nota;

import java.sql.*;

public class NotaDAO {

    public Nota buscar(int alunoId, int disciplinaId) {
        String sql = "SELECT * FROM notas WHERE aluno_id = ? AND disciplina_id = ?";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setInt(1, alunoId);
            ps.setInt(2, disciplinaId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Nota n = new Nota();
                n.setAlunoId(alunoId);
                n.setDisciplinaId(disciplinaId);
                n.setProfessorId(rs.getInt("professor_id"));
                n.setNota1(rs.getObject("nota1", Double.class));
                n.setNota2(rs.getObject("nota2", Double.class));
                n.setNota3(rs.getObject("nota3", Double.class));
                n.setNota4(rs.getObject("nota4", Double.class));
                return n;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    public void inserirOuAtualizar(Nota nova) {

        Nota atual = buscar(nova.getAlunoId(), nova.getDisciplinaId());

        if (atual == null) {
            inserir(nova);
            return;
        }

        if (nova.getNota1() != null) atual.setNota1(nova.getNota1());
        if (nova.getNota2() != null) atual.setNota2(nova.getNota2());
        if (nova.getNota3() != null) atual.setNota3(nova.getNota3());
        if (nova.getNota4() != null) atual.setNota4(nova.getNota4());

        atualizar(atual);
    }


    private void inserir(Nota n) {

        String sql = "INSERT INTO notas (aluno_id, disciplina_id, professor_id, nota1, nota2, nota3, nota4) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);

            ps.setInt(1, n.getAlunoId());
            ps.setInt(2, n.getDisciplinaId());
            ps.setInt(3, n.getProfessorId());
            ps.setObject(4, n.getNota1());
            ps.setObject(5, n.getNota2());
            ps.setObject(6, n.getNota3());
            ps.setObject(7, n.getNota4());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void atualizar(Nota n) {

        String sql =
            "UPDATE notas SET nota1 = ?, nota2 = ?, nota3 = ?, nota4 = ? " +
            "WHERE aluno_id = ? AND disciplina_id = ?";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);

            ps.setObject(1, n.getNota1());
            ps.setObject(2, n.getNota2());
            ps.setObject(3, n.getNota3());
            ps.setObject(4, n.getNota4());
            ps.setInt(5, n.getAlunoId());
            ps.setInt(6, n.getDisciplinaId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
