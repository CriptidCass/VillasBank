package com.villasbank.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Movimiento {
    private final LocalDateTime fecha;
    private final TipoMovimiento tipo;
    private final BigDecimal cantidad;
    private final String destinatario;

    public Movimiento(LocalDateTime fecha, TipoMovimiento tipo,
                        BigDecimal cantidad, String destinatario) {
    this.fecha = fecha;
    this.tipo = tipo;
    this.cantidad = cantidad;
    this.destinatario = destinatario;
    }

    public LocalDateTime getFecha() { return fecha; }
    public TipoMovimiento getTipo() { return tipo; }
    public BigDecimal getCantidad() { return cantidad; }
    public String getDestinatario() { return destinatario; }
}
