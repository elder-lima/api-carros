package com.api.carros.security;


import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;



import java.io.IOException;
import java.util.Map;

// Essa classe é o tratador global de erro 401 (Unauthorized) do Spring Security. O usuário NÃO está autenticado
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper; // Converter objetos Java → JSON

    public JwtAuthenticationEntryPoint(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    // Esse metodo é chamado automaticamente pelo Spring Security quando a autenticação falha. Nunca é chamado manualmente.
    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // Definindo o status HTTP: 401 Unauthorized
        response.setContentType("application/json"); // Definindo o tipo de resposta

        // Corpo da resposta
        Map<String, Object> body = Map.of(
                "status", 401,
                "error", "Unauthorized",
                "message", "Token ausente, inválido ou expirado"
        );

        // Jackson converte o Map em JSON
        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
