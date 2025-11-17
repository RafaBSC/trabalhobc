package com.sistema.login.repositories;

import com.sistema.login.model.LogLogin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogLoginRepository extends JpaRepository<LogLogin, Long> {
}
