package com.villasbank.util;

import java.util.Optional;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Window;


public class DialogoCodigo {
    
    public static Optional<String> pedir(Window owner) {
        TextInputDialog d = new TextInputDialog();
        d.initOwner(owner);
        d.setTitle("¡Verifica tu identidad!");
        d.setHeaderText("Ingresa el código de seguridad");
        d.setContentText("Código: ");
        d.setOnShown(e -> {
            d.setX(owner.getX() + (owner.getWidth() - d.getDialogPane().getWidth()));
            d.setY(owner.getY() + 40);
        });
        return d.showAndWait();
    }
}
