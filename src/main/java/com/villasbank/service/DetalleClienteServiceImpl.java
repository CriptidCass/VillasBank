package com.villasbank.service;

import java.util.List;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Cliente;
import com.villasbank.models.Movimiento;
import com.villasbank.repository.ClienteConsultaRepository;
import com.villasbank.repository.ClienteRepository;
import com.villasbank.repository.MovimientoRepository;

public class DetalleClienteServiceImpl implements DetalleClienteService {

    private final ClienteConsultaRepository consultaRepo;
    private final MovimientoRepository movimientoRepo;
    private final ClienteRepository clienteRepo;

    public DetalleClienteServiceImpl(ClienteConsultaRepository consultarepo, MovimientoRepository movimientorepo, ClienteRepository clienteRepo){
        this.consultaRepo = consultarepo;
        this.movimientoRepo = movimientorepo;
        this.clienteRepo = clienteRepo;
    }
    
    @Override
    public Cliente obtenerCliente(int idUsuario) throws ValidacionException {
        return consultaRepo.findById(idUsuario)
                .orElseThrow(() -> new ValidacionException("No se encontró al cliente"));
    }

    @Override
    public List<Movimiento> movimientosRecientes(Cliente cliente) {
        return movimientoRepo.findByCuenta(cliente.getIdCuenta(), MOVIMIENTOS_RECIENTES);
    }

    @Override
    public void eliminarCliente(Cliente cliente) throws ValidacionException {
        Cliente actual = obtenerCliente(cliente.getIdUsuario());
        if (actual.getSaldo().signum() != 0)
            throw new ValidacionException("Solo se puede eliminar un cliente con saldo de $0.00");

        boolean ok = clienteRepo.eliminar(actual.getIdUsuario(), actual.getIdCuenta());
        if (!ok)
            throw new ValidacionException("El saldo del cliente cambió. Vuelve a abrir el detalle e intenta de nuevo.");
    } 

}
