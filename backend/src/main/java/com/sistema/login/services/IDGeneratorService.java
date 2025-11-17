package com.sistema.login.services;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class IDGeneratorService {

    public String gerarID() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
}
