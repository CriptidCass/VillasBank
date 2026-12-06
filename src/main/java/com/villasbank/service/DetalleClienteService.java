package com.villasbank.service;

import java.util.List;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Cliente;
import com.villasbank.models.Movimiento;

public interface DetalleClienteService {
    int MOVIMIENTOS_RECIENTES = 5;
    Cliente obtenerCliente(int idUsuario) throws ValidacionException;
    List<Movimiento> movimientosRecientes(Cliente cliente);
    void eliminarCliente(Cliente cliente) throws ValidacionException;
}
