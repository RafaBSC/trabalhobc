package com.sistema.login;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class SistemaLoginApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaLoginApplication.class, args);
    }

    // ⚠️ ESTE BLOCO PODE FICAR TEMPORARIAMENTE, APENAS PARA GERAR O HASH
    @Bean
    public CommandLineRunner gerarHash() {
        return args -> {
            String senha = "rafa";
            String hash = new BCryptPasswordEncoder().encode(senha);
            System.out.println("HASH GERADO >>> " + hash);
        };
    }
}