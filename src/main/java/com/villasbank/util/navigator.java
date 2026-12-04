package com.villasbank.util;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class navigator {
    private static Stage stage;
    public static void init(Stage s) { stage = s; }

    public static void ir(String vista) {
          if (stage == null)
            throw new IllegalStateException("Navegador no inicializado: llama a Navegador.init(stage) en App");
        URL ruta = navigator.class.getResource("/pages/" + vista + ".fxml");
        if (ruta == null)
            throw new IllegalArgumentException("No se encontró /pages/" + vista + ".fxml");

        try {
            Parent root = new FXMLLoader(ruta).load();
            if (stage.getScene() == null) stage.setScene(new Scene(root));
            else stage.getScene().setRoot(root);
        } catch (IOException e) {
            throw new RuntimeException("Error al cargar " + vista, e);
        }
    }
     
}
