package com.villasbank.models;

public class RegistroRequest {
    private final String usuario, nombre, apellido, correo,
                         telefono, password, confirmar, codigoAdmin;

    public RegistroRequest(String usuario, String nombre, String apellido, String correo,
                           String telefono, String password, String confirmar, String codigoAdmin) {
        this.usuario = usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.password = password;
        this.confirmar = confirmar;
        this.codigoAdmin = codigoAdmin;
    }

    public String usuario() { return usuario; }
    public String nombre() { return nombre; }
    public String apellido() { return apellido; }
    public String correo() { return correo; }
    public String telefono() { return telefono; }
    public String password() { return password; }
    public String confirmar() { return confirmar; }
    public String codigoAdmin() { return codigoAdmin; }
}