package com.sistema.login.repositories;

import com.sistema.login.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    @Query("SELECT u FROM Usuario u JOIN FETCH u.grupo WHERE u.username = :username")
    Usuario findByUsername(@Param("username") String username);

    boolean existsByUsername(String username);
}
