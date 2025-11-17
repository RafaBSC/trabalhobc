package com.sistema.login.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "logs_acesso")
public class LogAcessoMongo {

    @Id
    private String id;

    private String usuario;

    private String acao;

    private LocalDateTime dataHora;
}
