package com.api.carros.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;

// Essa classe é um tratador global de erro 403 (Forbidden), O usuario está autenticado, Mas não tem permissão para acessar o recurso
@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper; // Converte objetos Java -> JSON

    public CustomAccessDeniedHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    // Esse metodo é executado quando o usuário já passou pelo JwtAuthFilter, O JWT é válido, mas a autorização falha.
    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN); // Definindo o status HTTP: HTTP 403 Forbidden
        response.setContentType("application/json"); // Definindo o tipo de resposta

        // Corpo da resposta
        Map<String, Object> body = Map.of(
                "status", 403,
                "error", "Forbidden",
                "message", "Você não tem permissão para acessar este recurso"
        );

        // Jackson converte o Map em JSON
        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
