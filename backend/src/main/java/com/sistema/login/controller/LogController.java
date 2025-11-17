package com.sistema.login.controller;

import com.sistema.login.model.LogAcessoMongo;
import com.sistema.login.model.LogLogin;
import com.sistema.login.repositories.LogAcessoMongoRepository;
import com.sistema.login.repositories.LogLoginRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
@CrossOrigin("*")
public class LogController {

    private final LogLoginRepository mysql;
    private final LogAcessoMongoRepository mongo;

    public LogController(LogLoginRepository mysql, LogAcessoMongoRepository mongo) {
        this.mysql = mysql;
        this.mongo = mongo;
    }

    @GetMapping("/mysql")
    public List<LogLogin> listarMySQL() {
        return mysql.findAll();
    }

    @GetMapping("/mongo")
    public List<LogAcessoMongo> listarMongo() {
        return mongo.findAll();
    }
}
