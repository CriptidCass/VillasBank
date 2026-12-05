package com.villasbank.repository;

import java.util.List;
import com.villasbank.models.Movimiento;

public interface MovimientoRepository {
    List<Movimiento> findByCuenta(int idCuenta, int limite);
}
