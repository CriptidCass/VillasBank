package com.villasbank.models;

public class Destinatario {
    private final int idUsuario;
    private final int idCuenta;
    private final String usuario, nombre, apellido, numeroCuenta;

    public Destinatario(int idUsuario, int idCuenta, String usuario,
                        String nombre, String apellido, String numeroCuenta) {
        this.idUsuario = idUsuario;
        this.idCuenta = idCuenta;
        this.usuario = usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroCuenta = numeroCuenta;
    }
    public int getIdUsuario() { return idUsuario; }
    public int getIdCuenta() { return idCuenta; }
    public String getUsuario() { return usuario; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
}