package com.villasbank.models;

import java.math.BigDecimal;

public class Cliente {
    private final int idUsuario;
    private final String usuario, nombre, apellido;
    private final int idCuenta;
    private final String numeroCuenta;
    private final BigDecimal saldo;

    public Cliente(int idUsuario, String usuario, String nombre, String apellido, int idCuenta, String numeroCuenta, BigDecimal saldo) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.idCuenta = idCuenta;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public int getIdUsuario() { 
        return  idUsuario; 
    }

    public String getUsuario() {
        return usuario;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }
}
