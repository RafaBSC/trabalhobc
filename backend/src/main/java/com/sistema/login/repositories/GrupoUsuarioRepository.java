package com.sistema.login.repositories;

import com.sistema.login.repositories.GrupoUsuarioRepository;
import com.sistema.login.model.GrupoUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoUsuarioRepository extends JpaRepository<GrupoUsuario, String> {
    boolean existsByNome(String nome);
}
