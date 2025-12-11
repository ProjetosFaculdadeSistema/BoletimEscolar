package com.mycompany.boletimescolar.dao;

import com.mycompany.boletimescolar.database.Conexao;
import com.mycompany.boletimescolar.model.Boletim;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoletimDAO {

    public List<Boletim> gerarBoletim(int alunoId) {
        List<Boletim> lista = new ArrayList<>();

        String sql =
            "SELECT d.nome AS disciplina, " +
            "       n.nota1, n.nota2, n.nota3, n.nota4 " +
            "FROM notas n " +
            "INNER JOIN disciplinas d ON d.id = n.disciplina_id " +
            "WHERE n.aluno_id = ?";

        try {
            PreparedStatement ps = Conexao.conectar().prepareStatement(sql);
            ps.setInt(1, alunoId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                double nota1 = rs.getDouble("nota1");
                double nota2 = rs.getDouble("nota2");
                double nota3 = rs.getDouble("nota3");
                double nota4 = rs.getDouble("nota4");

                double media =
                        (
                                (Double.isNaN(nota1) ? 0 : nota1) +
                                (Double.isNaN(nota2) ? 0 : nota2) +
                                (Double.isNaN(nota3) ? 0 : nota3) +
                                (Double.isNaN(nota4) ? 0 : nota4)
                        ) / 4;

                Boletim b = new Boletim();
                b.setDisciplina(rs.getString("disciplina"));
                b.setNota(media);

                lista.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
