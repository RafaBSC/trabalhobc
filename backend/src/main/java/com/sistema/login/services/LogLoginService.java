package com.sistema.login.services;

import com.sistema.login.model.LogLogin;
import com.sistema.login.repositories.LogLoginRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LogLoginService {

    private final LogLoginRepository repo;

    public LogLoginService(LogLoginRepository repo) {
        this.repo = repo;
    }

    public void registrar(String usuario, String status) {
        LogLogin log = new LogLogin();
        log.setUsuario(usuario);
        log.setStatus(status);
        log.setDataHora(LocalDateTime.now());
        repo.save(log);
    }
}
