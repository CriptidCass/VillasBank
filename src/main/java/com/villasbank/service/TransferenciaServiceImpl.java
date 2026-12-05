package com.villasbank.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Cuenta;
import com.villasbank.models.Destinatario;
import com.villasbank.models.User;
import com.villasbank.repository.CuentaRepository;
import com.villasbank.repository.TransferenciaRepository;
import com.villasbank.util.Montos;

public class TransferenciaServiceImpl implements TransferenciaService {
    
    private final CuentaRepository cuentaRepo;
    private final TransferenciaRepository transferenciaRepo;

    public TransferenciaServiceImpl(CuentaRepository cuentaRepo,
                                    TransferenciaRepository transferenciaRepo) {
        this.cuentaRepo = cuentaRepo;
        this.transferenciaRepo = transferenciaRepo;
    }

    @Override 
    public BigDecimal validarMonto(String cantidad) throws ValidacionException {
        return Montos.leer(cantidad);
    }

    @Override 
    public Destinatario buscarDestinatario(User origen, String texto) throws ValidacionException {
        if (texto == null || texto.isBlank())
            throw new ValidacionException("Escribe el usuario o el número de cuenta del destinatario");

        Destinatario destino = transferenciaRepo.buscarDestinatario(texto.trim())
        .orElseThrow(() -> new ValidacionException("No se encontró ningun Usuario con ese nombre o número de cuenta"));

        if (destino.getIdUsuario() == origen.getId())
            throw new ValidacionException("No puedes tranferirte a ti mismo >:(");
        return destino;
    }

    @Override 
    public void transferir(User origen, Destinatario destino, BigDecimal monto)
        throws ValidacionException {
            Cuenta cuentaOrigen = cuentaRepo.findByUsuario(origen.getId())
                    .orElseThrow(() -> new ValidacionException("No tienes una cuenta asignada")); 
        if (cuentaOrigen.getId() == destino.getIdCuenta())
            throw new ValidacionException("No puedes transferirte a tu propia cuenta");

        boolean ok = transferenciaRepo.transferir(
                cuentaOrigen.getId(), destino.getIdCuenta(), monto, LocalDateTime.now());
        if (!ok)
            throw new ValidacionException("Saldo insuficiente para realizar la transferencia");
   
    }
}
