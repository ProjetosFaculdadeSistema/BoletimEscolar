package com.mycompany.boletimescolar.controller;

import com.mycompany.boletimescolar.Session;
import com.mycompany.boletimescolar.dao.UsuarioDAO;
import com.mycompany.boletimescolar.model.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class UsuarioController {

    @FXML private TextField txtLogin;
    @FXML private TextField txtSenha;
    @FXML private TextField txtTipo;
    @FXML private TableView<Usuario> tabela;
    @FXML private TableColumn<Usuario, Integer> colId;
    @FXML private TableColumn<Usuario, String> colLogin;
    @FXML private TableColumn<Usuario, String> colSenha;
    @FXML private TableColumn<Usuario, String> colTipo;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colLogin.setCellValueFactory(new PropertyValueFactory<>("login"));
        colSenha.setCellValueFactory(new PropertyValueFactory<>("senha"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        carregar();
    }

    public void carregar() {
        tabela.setItems(FXCollections.observableArrayList(dao.buscarTodos()));
    }

    public void salvar() {
        Usuario u = new Usuario();
        u.setLogin(txtLogin.getText());
        u.setSenha(txtSenha.getText());
        u.setTipo(txtTipo.getText());

        dao.inserir(u);

        txtLogin.clear();
        txtSenha.clear();
        txtTipo.clear();

        carregar();
    }

    public void voltar() {
        Stage s = Session.getStage();
        ViewLoader.load(s, "/com/mycompany/boletimescolar/view/AdminMenuView.fxml");
    }
}
