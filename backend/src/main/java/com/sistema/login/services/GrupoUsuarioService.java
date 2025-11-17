package com.sistema.login.services;

import com.sistema.login.model.GrupoUsuario;
import com.sistema.login.repositories.GrupoUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrupoUsuarioService {

    private final GrupoUsuarioRepository repo;
    private final IDGeneratorService idGen;

    public GrupoUsuarioService(GrupoUsuarioRepository repo, IDGeneratorService idGen) {
        this.repo = repo;
        this.idGen = idGen;
    }

    public GrupoUsuario criar(String nome) {
        if (repo.existsByNome(nome))
            throw new RuntimeException("Grupo já existe: " + nome);

        GrupoUsuario g = new GrupoUsuario();
        g.setId(idGen.gerarID());
        g.setNome(nome);
        return repo.save(g);
    }

    public List<GrupoUsuario> listar() {
        return repo.findAll();
    }
}
