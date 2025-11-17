package com.sistema.login.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "log_logins")
@Data
public class LogLogin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Este pode ser AUTO pois não é crítico
    private Long id;

    private String usuario;

    private LocalDateTime dataHora;

    private String status; // SUCESSO / FALHA
}
