package com.mycompany.boletimescolar.dao;

import com.mycompany.boletimescolar.database.Conexao;
import com.mycompany.boletimescolar.model.Matricula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {

    public void inserir(Matricula m) {
        String sql = "INSERT INTO aluno_turma (aluno_id, turma_id) VALUES (?, ?)";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setInt(1, m.getAlunoId());
            ps.setInt(2, m.getTurmaId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Matricula> buscarTodos() {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT * FROM aluno_turma";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Matricula m = new Matricula();
                m.setId(rs.getInt("id"));
                m.setAlunoId(rs.getInt("aluno_id"));
                m.setTurmaId(rs.getInt("turma_id"));
                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
