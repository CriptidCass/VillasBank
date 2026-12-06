package com.villasbank.util;

import com.villasbank.models.User;

public final class Sesion {
    
    private static User usuarioActual;
    private static int clienteSeleccionado;

    private Sesion(){}

    public static void iniciar(User usuario) { usuarioActual = usuario; }
    public static User getUsuario() { return usuarioActual; }

    public static void seleccionarCliente(int idUsuario) { clienteSeleccionado = idUsuario; }
    public static int getClienteSeleccionado() { return clienteSeleccionado; }

    public static void cerrar() { usuarioActual = null;
        clienteSeleccionado = 0;
     }
}
