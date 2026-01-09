package com.api.carros.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    // OncePerRequestFilter é um filtro do Spring. Garante que esse filtro será executado uma única vez por requisição. Sem ele o filtro poderia rodar múltiplas vezes, gerar autenticações duplicadas

    private final UserDetailsService userDetailsService; // Componente que busca o usuário no banco e Converte para UserDetails

    public JwtAuthFilter(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // Esse metodo é executado para TODA requisição que passa pelo Spring Security
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization"); // Lendo o Header Authorization

        // Se NÃO existe token: O filtro não bloqueia, Apenas deixa a requisição seguir. O filtro NÃO decide autorização. Ele apenas tenta autenticar se houver token.
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7); // Extração do token, remove o "Bearer "
        String usename = JwtUtil.extractUsername(token); // Extração do username

        // Verificação do SecurityContext, evita sobrescrever autenticação existente, evita bugs em filtros encadeados
        if (usename != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(usename); // Carregar usuário do banco
            if (JwtUtil.validateToken(token)) { // Validação do token

                // Criar Authentication, É o objeto que representa: Esse usuário está autenticado
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // Colocar no SecurityContext, Aqui diz ao Spring: Esse request está autenticado
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
