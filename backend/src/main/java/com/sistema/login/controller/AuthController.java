package com.sistema.login.controller;

import com.sistema.login.dto.LoginRequest;
import com.sistema.login.dto.LoginResponse;
import com.sistema.login.services.LoginService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AuthController {

    private final LoginService loginService;

    public AuthController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return loginService.login(request);
    }
}
