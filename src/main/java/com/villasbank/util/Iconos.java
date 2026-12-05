package com.villasbank.util;

import java.io.InputStream;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Iconos {

    private Iconos() {}

    public static boolean poner(ImageView vista, String archivo) {
        InputStream in = Iconos.class.getResourceAsStream("/assets/icons/" +archivo);
        if (in ==  null) return false;
        vista.setImage(new Image(in));
        return true;
    }
}
