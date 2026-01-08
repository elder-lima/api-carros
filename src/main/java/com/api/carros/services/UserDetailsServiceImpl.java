package com.api.carros.services;

import com.api.carros.entities.Usuario;
import com.api.carros.repositories.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository repository;

    public UserDetailsServiceImpl(UsuarioRepository repository) {
        this.repository = repository;
    }

    // Esse metodo é chamado automaticamente quando usuario faz login, O JwtAuthFilter valida um token e O Spring precisa autenticar alguém
    // Esse metodo não chamado manualmente
    @Override
    public UserDetails loadUserByUsername(String username) {
        Usuario usuario = repository.findByUsername(username) // Busca o usuário pelo username
                .orElseThrow(() -> new UsernameNotFoundException("User not found")); // Se não encontra retorna 401 Unauthorized

        // Criação do UserDetails
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles("USER")
                .build();
    }
}