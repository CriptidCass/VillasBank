package com.villasbank.service;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.RegistroRequest;
import com.villasbank.models.User;

public interface RegistroService {
    boolean esCorreoAdmin(String correo);
    User registrar(RegistroRequest datos) throws ValidacionException;
}
