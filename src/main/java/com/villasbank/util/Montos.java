package com.villasbank.util;

import java.math.BigDecimal;
import com.villasbank.exception.ValidacionException;

public final class Montos {
    private static final BigDecimal MAXIMO = new BigDecimal("10000.00");
    private Montos() {}

    public static BigDecimal leer(String texto) throws ValidacionException {
        if (texto == null || texto.isBlank())
            throw new ValidacionException("Ingresa la cantidad");

        BigDecimal monto;
        try {
            monto = new BigDecimal(texto.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            throw new ValidacionException("La cantidad no es válida");}

        if (monto.signum() <= 0)
            throw new ValidacionException("La cantidad debe ser mayor a 0");
        if (monto.scale() > 2)
            throw new ValidacionException("Usa máximo 2 decimales");
        if (monto.compareTo(MAXIMO) > 0)
            throw new ValidacionException("El monto máximo por operación es de $10,000.00");
        return monto;
    }
}