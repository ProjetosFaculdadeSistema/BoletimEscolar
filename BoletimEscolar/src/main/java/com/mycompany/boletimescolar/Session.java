package com.mycompany.boletimescolar;

import com.mycompany.boletimescolar.model.Usuario;
import javafx.stage.Stage;

public class Session {

    private static Usuario usuarioLogado;
    private static Stage stage;

    public static void setUsuario(Usuario u) {
        usuarioLogado = u;
    }

    public static Usuario getUsuario() {
        return usuarioLogado;
    }

    public static void setStage(Stage s) {
        stage = s;
    }

    public static Stage getStage() {
        return stage;
    }
}
