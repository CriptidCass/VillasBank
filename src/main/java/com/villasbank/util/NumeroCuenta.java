package com.villasbank.util;

import java.security.SecureRandom;

public class NumeroCuenta {

    private NumeroCuenta(){}

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generar(){
        long n = 1_000_000_000L + (long) (RANDOM.nextDouble() * 9_000_000_000L);
        return Long.toString(n); 
    }

    public static String enmascarar(String numero){
        if (numero == null || numero.length() <= 4) return numero;
        return "****" + numero.substring(numero.length() - 4);
    }
    
}
