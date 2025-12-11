package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.NotaDAO;
import com.mycompany.boletimescolar.model.Nota;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NotaController {

    @FXML private TextField txtAlunoId;
    @FXML private TextField txtDisciplinaId;
    @FXML private TextField txtValor;
    @FXML private ComboBox<String> comboNota;

    private final NotaDAO dao = new NotaDAO();

    @FXML
    public void initialize() {

        comboNota.setItems(FXCollections.observableArrayList(
                "Nota 1", "Nota 2", "Nota 3", "Nota 4"
        ));

        comboNota.getSelectionModel().selectFirst();
    }

    @FXML
    public void salvar() {
        try {
            int alunoId = Integer.parseInt(txtAlunoId.getText());
            int disciplinaId = Integer.parseInt(txtDisciplinaId.getText());
            double valor = Double.parseDouble(txtValor.getText());

            Nota n = new Nota();
            n.setAlunoId(alunoId);
            n.setDisciplinaId(disciplinaId);
            n.setProfessorId(Session.getUsuario().getId()); // professor da sessão

            String escolha = comboNota.getSelectionModel().getSelectedItem();

            switch (escolha) {
                case "Nota 1": n.setNota1(valor); break;
                case "Nota 2": n.setNota2(valor); break;
                case "Nota 3": n.setNota3(valor); break;
                case "Nota 4": n.setNota4(valor); break;
            }

            dao.inserirOuAtualizar(n);

            txtAlunoId.clear();
            txtDisciplinaId.clear();
            txtValor.clear();

            System.out.println("Nota lançada com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void voltar() {
        Stage s = (Stage) txtAlunoId.getScene().getWindow();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/ProfessorMenuView.fxml");
    }
}
