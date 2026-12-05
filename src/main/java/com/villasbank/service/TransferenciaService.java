package com.villasbank.service;

import java.math.BigDecimal;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.Destinatario;
import com.villasbank.models.User;

public interface TransferenciaService {
    BigDecimal validarMonto(String cantidad) throws ValidacionException;
    Destinatario buscarDestinatario(User origen, String texto) throws ValidacionException;
    void transferir(User origen, Destinatario destino, BigDecimal monto) throws ValidacionException;
}
