package com.villasbank.models;

import java.math.BigDecimal;

public class Cuenta {
    private final int id;
    private final int idUsuario;
    private final String numero;
    private final BigDecimal saldo;

    public Cuenta(int id, int idUsuario, String numero, BigDecimal saldo) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.numero = numero;
        this.saldo = saldo;
    }

    public int getId() {
        return id;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNumero() {
        return numero;
    }

    public BigDecimal getSaldo(){
        return saldo;
    }
    
}
