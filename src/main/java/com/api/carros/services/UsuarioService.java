package com.api.carros.services;

import com.api.carros.entities.Usuario;
import com.api.carros.entities.dtos.LoginRequestDTO;
import com.api.carros.entities.dtos.RegisterRequestDTO;
import com.api.carros.repositories.UsuarioRepository;
import com.api.carros.security.JwtUtil;
import com.api.carros.services.exceptions.ConflictException;
import com.api.carros.services.exceptions.UnauthorizedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario registrarUsuario(RegisterRequestDTO dto) {

        if (buscarPorUsername(dto.username()).isPresent()) {
            throw new ConflictException("Usuario já existe");
        }

        String senhaCriptografada = passwordEncoder.encode(dto.password());
        Usuario usuario = new Usuario(dto.username(), senhaCriptografada);
        repository.save(usuario);
        return usuario;
    }

    public Optional<Usuario> buscarPorUsername(String username) {
        return repository.findByUsername(username);
    }

    public String login(LoginRequestDTO dto) {

        Usuario usuario = buscarPorUsername(dto.username()).orElseThrow(() -> new UnauthorizedException("Credenciais inválidas")); // Se não existir lança 401 UnauthorizedException

        // Validação da senha
        if (!passwordEncoder.matches(dto.password(), usuario.getPassword())) { // o matches Aplica o mesmo algoritmo (BCrypt) e Compara os hashes
            throw new UnauthorizedException("Credenciais inválidas"); // lança 401 UnauthorizedException
        }

        // Geração do JWT, cria um JWT assinado. o JWT precisa identificar quem é o usuário autenticado, O username vira o subject (sub) do token
        return JwtUtil.generateToken(usuario.getUsername());
    }


}
