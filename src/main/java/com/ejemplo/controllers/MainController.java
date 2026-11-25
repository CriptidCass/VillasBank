package com.ejemplo.controllers;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class MainController {
    
    public void saludar(){
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Ventana de prueba");
        alert.setContentText("El que lo lea me debe un chocolate");
        alert.showAndWait();
    }
}
