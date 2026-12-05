package com.villasbank.service;

import java.util.List;
import com.villasbank.models.Movimiento;
import com.villasbank.models.User;

public interface MovimientoService {
    
    int LIMITE = 50;
    List<Movimiento> obtenerMovimientos(User usuario);
}
