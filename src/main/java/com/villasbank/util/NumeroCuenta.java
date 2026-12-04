package com.villasbank.util;

public class NumeroCuenta {

    private NumeroCuenta(){}

    public static String desdeIdUsuario( int idUsuario) {
        return String.format("1000%06d", idUsuario);
    }
    
}
