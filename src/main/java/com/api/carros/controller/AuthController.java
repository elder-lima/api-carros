package com.api.carros.controller;

import com.api.carros.entities.dtos.LoginRequestDTO;
import com.api.carros.entities.dtos.RegisterRequestDTO;
import com.api.carros.entities.dtos.TokenResponseDTO;
import com.api.carros.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequestDTO request) {
        service.registrarUsuario(request);
        return ResponseEntity.status(201).build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody @Valid LoginRequestDTO request) {
        String token = service.login(request);
        return ResponseEntity.ok(new TokenResponseDTO(token));
    }

}
