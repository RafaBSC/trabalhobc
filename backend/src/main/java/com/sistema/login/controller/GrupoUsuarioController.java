package com.sistema.login.controller;

import com.sistema.login.model.GrupoUsuario;
import com.sistema.login.services.GrupoUsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grupos")
@CrossOrigin("*")
public class GrupoUsuarioController {

    private final GrupoUsuarioService service;

    public GrupoUsuarioController(GrupoUsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public GrupoUsuario criar(@RequestParam String nome) {
        return service.criar(nome);
    }

    @GetMapping
    public List<GrupoUsuario> listar() {
        return service.listar();
    }
}
