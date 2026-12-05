package com.villasbank.service;

import java.util.List;
import com.villasbank.models.Movimiento;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepository;
import com.villasbank.repository.MovimientoRepository;

public class MovimientoServiceImpl implements MovimientoService {

    private final CuentaRepository cuentaRepo;
    private final MovimientoRepository movimientoRepo;

    public MovimientoServiceImpl(CuentaRepository cuentaRepo, MovimientoRepository movimientoRepo) {
        this.cuentaRepo = cuentaRepo;
        this.movimientoRepo = movimientoRepo;
    }

    @Override
    public List<Movimiento> obtenerMovimientos(User usuario) {
        return cuentaRepo.findByUsuario(usuario.getId())
                .map(cuenta -> movimientoRepo.findByCuenta(cuenta.getId(), LIMITE))
                .orElse(List.of());
    }
}