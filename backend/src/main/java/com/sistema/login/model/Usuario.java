package com.sistema.login.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {

    @Id
    private String id; // Gerado manualmente

    @Column(nullable = false, unique = true, length = 60)
    private String username;

    @Column(nullable = false, length = 120)
    private String senha;

    @ManyToOne
    @JoinColumn(name = "grupo_id", nullable = false)
    private GrupoUsuario grupo;
}
