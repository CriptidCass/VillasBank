package com.villasbank.models;

public enum TipoMovimiento {
    DEPOSITO("Depósito"),
    ENVIADA("Transferencia"),
    RECIBIDA("Transf. recibida");

    private final String etiqueta;

    TipoMovimiento(String etiqueta) { this.etiqueta = etiqueta; }

    public String getEtiqueta() { return etiqueta; }
}
