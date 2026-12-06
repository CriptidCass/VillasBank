package com.villasbank.service;

import java.util.List;

import com.villasbank.models.Cliente;

public interface ClienteService {
    List<Cliente> buscarClientes(String texto);
}
