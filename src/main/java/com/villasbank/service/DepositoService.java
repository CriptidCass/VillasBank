package com.villasbank.service;

import com.villasbank.exception.ValidacionException;
import com.villasbank.models.User;

public interface DepositoService {
    int MINUTOS_VIGENCIA = 5;
    
    //Esto va a sumular un sms, va a generar y gardar un codigo de verificacion y lo va a devolver
    String generarCodigo();

    void depositar(User usuario, String cantidad, String codigo) throws ValidacionException;
}
