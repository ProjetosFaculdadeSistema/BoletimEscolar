package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.dao.DisciplinaDAO;
import com.mycompany.boletimescolar.model.Disciplina;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import com.mycompany.boletimescolar.Session;

public class DisciplinaController {

    @FXML
    private TextField txtNome;

    @FXML
    private TableView<Disciplina> tabela;

    @FXML
    private TableColumn<Disciplina, Integer> colId;

    @FXML
    private TableColumn<Disciplina, String> colNome;

    private final DisciplinaDAO dao = new DisciplinaDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        carregar();
    }

    public void carregar() {
        tabela.setItems(FXCollections.observableArrayList(dao.buscarTodos()));
    }

    public void salvar() {
        Disciplina d = new Disciplina();
        d.setNome(txtNome.getText());
        dao.inserir(d);
        txtNome.clear();
        carregar();
    }

    public void voltar() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AdminMenuView.fxml");
    }
}
