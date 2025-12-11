package com.mycompany.boletimescolar.dao;

import com.mycompany.boletimescolar.database.Conexao;
import com.mycompany.boletimescolar.model.Turma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO {

    public void inserir(Turma t) {
        String sql = "INSERT INTO turmas (nome) VALUES (?)";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setString(1, t.getNome());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Turma> buscarTodos() {
        List<Turma> lista = new ArrayList<>();
        String sql = "SELECT * FROM turmas";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Turma t = new Turma();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                lista.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
