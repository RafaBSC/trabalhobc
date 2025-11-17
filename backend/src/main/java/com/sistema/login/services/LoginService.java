package com.sistema.login.services;

import com.sistema.login.dto.LoginRequest;
import com.sistema.login.dto.LoginResponse;
import com.sistema.login.model.Usuario;
import com.sistema.login.repositories.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UsuarioRepository repo;
    private final LogLoginService logMySQL;
    private final LogAcessoMongoService logMongo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginService(UsuarioRepository repo,
                        LogLoginService logMySQL,
                        LogAcessoMongoService logMongo) {
        this.repo = repo;
        this.logMySQL = logMySQL;
        this.logMongo = logMongo;
    }

    public LoginResponse login(LoginRequest request) {

        Usuario u = repo.findByUsername(request.getUsername());

        if (u == null) {
            logMySQL.registrar(request.getUsername(), "FALHA");
            return new LoginResponse(false, "Usuário não encontrado", null, null);
        }

        if (!encoder.matches(request.getSenha(), u.getSenha())) {
            logMySQL.registrar(request.getUsername(), "FALHA");
            return new LoginResponse(false, "Senha incorreta", null, null);
        }

        logMySQL.registrar(u.getUsername(), "SUCESSO");
        logMongo.registrar(u.getUsername(), "LOGIN");

        return new LoginResponse(true, "Login efetuado", u.getUsername(), u.getGrupo().getNome());
    }
}
