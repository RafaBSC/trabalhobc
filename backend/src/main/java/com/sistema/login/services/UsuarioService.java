package com.sistema.login.services;

import com.sistema.login.model.Usuario;
import com.sistema.login.model.GrupoUsuario;
import com.sistema.login.repositories.UsuarioRepository;
import com.sistema.login.repositories.GrupoUsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final GrupoUsuarioRepository grupoRepo;
    private final IDGeneratorService idGen;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository repo,
                          GrupoUsuarioRepository grupoRepo,
                          IDGeneratorService idGen) {
        this.repo = repo;
        this.grupoRepo = grupoRepo;
        this.idGen = idGen;
    }

    public Usuario criar(String username, String senha, String grupoId) {

        if (repo.existsByUsername(username))
            throw new RuntimeException("Usuário já existe: " + username);

        GrupoUsuario g = grupoRepo.findById(grupoId)
                .orElseThrow(() -> new RuntimeException("Grupo não encontrado"));

        Usuario u = new Usuario();
        u.setId(idGen.gerarID());
        u.setUsername(username);
        u.setSenha(encoder.encode(senha));
        u.setGrupo(g);

        return repo.save(u);
    }

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Usuario buscar(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public Usuario atualizar(String id, String username, String senha, String grupoId) {
        Usuario u = buscar(id);

        u.setUsername(username);

        if (senha != null && !senha.isBlank()) {
            u.setSenha(encoder.encode(senha));
        }

        GrupoUsuario g = grupoRepo.findById(grupoId)
                .orElseThrow(() -> new RuntimeException("Grupo não encontrado"));

        u.setGrupo(g);

        return repo.save(u);
    }

    public void deletar(String id) {
        repo.deleteById(id);
    }
}
