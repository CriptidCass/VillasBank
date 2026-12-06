package com.villasbank.repository;

import java.util.List;
import java.util.Optional;

import com.villasbank.models.Cliente;

public interface ClienteConsultaRepository {
    List<Cliente> buscar(String texto);
    
    Optional<Cliente> findById(int idUsuario);
}
