package com.villasbank.util;

import com.villasbank.models.User;

public final class Sesion {
    
    private static User usuarioActual;

    private Sesion(){}

    public static void iniciar(User usuario) { usuarioActual = usuario; }
    public static User getUsuario() { return usuarioActual; }
    public static void cerrar() { usuarioActual = null; }
}
