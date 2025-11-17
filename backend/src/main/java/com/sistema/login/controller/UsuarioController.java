package com.sistema.login.controller;

import com.sistema.login.model.Usuario;
import com.sistema.login.services.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario criar(
            @RequestParam String username,
            @RequestParam String senha,
            @RequestParam String grupoId) {

        return service.criar(username, senha, grupoId);
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable String id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Usuario atualizar(
            @PathVariable String id,
            @RequestParam String username,
            @RequestParam(required = false) String senha,
            @RequestParam String grupoId) {

        return service.atualizar(id, username, senha, grupoId);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        service.deletar(id);
    }
}
