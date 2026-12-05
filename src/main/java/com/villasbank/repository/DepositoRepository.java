package com.villasbank.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface DepositoRepository {
    // aquí se va a registrar el deposito y sumar el salgo. va a devolver un false si el código no es valido
    boolean registrar(int idCuenta, BigDecimal monto, String codigo, LocalDateTime ahora);
}
