package com.sistema.login.services;

import com.sistema.login.model.LogAcessoMongo;
import com.sistema.login.repositories.LogAcessoMongoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LogAcessoMongoService {

    private final LogAcessoMongoRepository repo;

    public LogAcessoMongoService(LogAcessoMongoRepository repo) {
        this.repo = repo;
    }

    public void registrar(String usuario, String acao) {
        LogAcessoMongo log = new LogAcessoMongo();
        log.setUsuario(usuario);
        log.setAcao(acao);
        log.setDataHora(LocalDateTime.now());
        repo.save(log);
    }
}
