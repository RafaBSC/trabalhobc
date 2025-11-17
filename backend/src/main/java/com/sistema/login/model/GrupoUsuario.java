package com.sistema.login.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "grupos_usuarios")
@Data
public class GrupoUsuario {

    @Id
    private String id; // ID gerado manualmente

    @Column(nullable = false, unique = true, length = 50)
    private String nome;
}