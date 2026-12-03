package com.villasbank.util;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class navigator {
    private static Stage stage;
    public static void init(Stage s) { stage = s; }

    public static void ir(String vista) {
        try {
             FXMLLoader loader = new FXMLLoader(navigator.class.getResource("com/villasbank/pages/" + vista + ".fxml"));
            stage.setScene(new Scene(loader.load()));
        } catch (IOException e) {
            System.err.println("Error, pagina no encontrada");
            throw new RuntimeException(e);
        }
    } 
}
