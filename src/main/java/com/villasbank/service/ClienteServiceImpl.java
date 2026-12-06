package com.villasbank.service;

import java.util.List;

import com.villasbank.models.Cliente;
import com.villasbank.repository.ClienteConsultaRepository;

public class ClienteServiceImpl implements ClienteService{

    private final ClienteConsultaRepository repo;

    public ClienteServiceImpl(ClienteConsultaRepository repo) {
        this.repo = repo;
    }
    
    @Override 
    public List<Cliente> buscarClientes(String texto) {
        return repo.buscar(texto == null ? "" : texto.trim());
    }
}
