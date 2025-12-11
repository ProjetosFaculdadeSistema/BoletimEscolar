package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.BoletimDAO;
import com.mycompany.boletimescolar.model.Boletim;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class BoletimController {

    @FXML private TextField txtAlunoId;
    @FXML private TableView<Boletim> tabela;
    @FXML private TableColumn<Boletim, String> colDisciplina;
    @FXML private TableColumn<Boletim, Double> colNota;

    private final BoletimDAO dao = new BoletimDAO();

    @FXML
    public void initialize() {
        colDisciplina.setCellValueFactory(c ->
            new javafx.beans.property.SimpleStringProperty(c.getValue().getDisciplina())
        );

        colNota.setCellValueFactory(c ->
            new javafx.beans.property.SimpleDoubleProperty(c.getValue().getNota()).asObject()
        );
    }

    public void gerar() {
        try {
            int alunoId = Integer.parseInt(txtAlunoId.getText());
            tabela.setItems(FXCollections.observableArrayList(dao.gerarBoletim(alunoId)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void voltar() {
        Stage s = Session.getStage();
        String tipo = Session.getUsuario().getTipo().toUpperCase();

        switch (tipo) {
            case "ADMIN":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AdminMenuView.fxml");
                break;
            case "PROFESSOR":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/ProfessorMenuView.fxml");
                break;
            case "ALUNO":
                ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoMenuView.fxml");
                break;
        }
    }
}
