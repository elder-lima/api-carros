package com.api.carros.config;

import com.api.carros.security.CustomAccessDeniedHandler;
import com.api.carros.security.JwtAuthFilter;
import com.api.carros.security.JwtAuthenticationEntryPoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Essa classe define beans de configuração. Tudo com @Bean aqui será gerenciado pelo Spring
@EnableWebSecurity  // Essa aplicação tem regras de segurança customizadas
public class SecurityConfig {

    // Responsável por transformar um token JWT em um usuário autenticado.
    private final JwtAuthFilter jwtAuthFilter; // filtro customizado, Intercepta toda requisição e lê o header Authorization, Validar JWT, Criar objeto de autenticação
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint; // Executado quando Usuário NÃO está autenticado, Token ausente / inválido / expirado. Resultado: HTTP 401
    private final CustomAccessDeniedHandler customAccessDeniedHandler; // Executado quando Usuário está autenticado Mas não tem permissão, Resultado: HTTP 403

    public SecurityConfig(JwtAuthFilter jwtAuthFilter, JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint, CustomAccessDeniedHandler customAccessDeniedHandler) {
        this.jwtAuthFilter = jwtAuthFilter;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
        this.customAccessDeniedHandler = customAccessDeniedHandler;
    }

    // Componente central de autenticação do Spring Security, responsável por: Receber login + senha e Delegar para um AuthenticationProvider
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // Criptografia de senha
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // BCrypt Hash forte
    }

    // Esse metodo define toda a política de segurança da aplicação.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable()) // CSRF é proteção para session/cookie, Usando JWT + stateless
                .sessionManagement(session -> // Cada request é independente, JWT carrega o estado
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) // Cada requisição precisa se autenticar sozinha
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint) // Não autenticado (401)
                        .accessDeniedHandler(customAccessDeniedHandler) // Autenticado, mas Sem permissão (403)
                )
                .authorizeHttpRequests(auth -> auth // Aqui define QUEM pode acessar O QUÊ.
                        .requestMatchers("/auth/**").permitAll() // Qualquer rota que comece com /auth/ NÃO precisa de autenticação, é Público
                        .anyRequest().authenticated() // Qualquer outra rota Precisa estar autenticado, JWT obrigatório
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class); // Será executado meu filtro JWT ANTES do filtro padrão de login do Spring

        return http.build();
    }


}
