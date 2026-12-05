package com.villasbank.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import com.villasbank.models.Destinatario;

public interface TransferenciaRepository {
    
    //este optional busca por nombre de usuario o por número de cuenta exacto.
    Optional<Destinatario> buscarDestinatario(String texto);

    //Descuenta, transfiere y registra. devuelve false su el saldo no alcanza.
    boolean transferir(int idOrigen, int idDestino, BigDecimal monto, LocalDateTime ahora);
}
