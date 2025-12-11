package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.BoletimDAO;
import com.mycompany.boletimescolar.model.Boletim;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class AlunoBoletimController {

    @FXML
    private TableView<Boletim> tabela;

    @FXML
    private TableColumn<Boletim, String> colDisciplina;

    @FXML
    private TableColumn<Boletim, Double> colMedia;

    private final BoletimDAO dao = new BoletimDAO();

    @FXML
    public void initialize() {

        colDisciplina.setCellValueFactory(
                c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getDisciplina())
        );

        colMedia.setCellValueFactory(
                c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getNota()).asObject()
        );

        carregarBoletim();
    }

    private void carregarBoletim() {
        int alunoId = Session.getUsuario().getId(); // ID do aluno logado
        tabela.setItems(FXCollections.observableArrayList(dao.gerarBoletim(alunoId)));
    }

    @FXML
    public void voltar() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AlunoMenuView.fxml");
    }
}
