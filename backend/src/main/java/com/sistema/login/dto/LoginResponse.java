package com.sistema.login.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private boolean sucesso;
    private String mensagem;
    private String usuario;
    private String grupo;
}
