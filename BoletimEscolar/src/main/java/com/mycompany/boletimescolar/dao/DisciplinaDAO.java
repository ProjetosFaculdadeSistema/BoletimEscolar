package com.mycompany.boletimescolar.dao;

import com.mycompany.boletimescolar.database.Conexao;
import com.mycompany.boletimescolar.model.Disciplina;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDAO {

    public void inserir(Disciplina d) {
        String sql = "INSERT INTO disciplinas (nome) VALUES (?)";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setString(1, d.getNome());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Disciplina> buscarTodos() {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT * FROM disciplinas";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Disciplina d = new Disciplina();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                lista.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
