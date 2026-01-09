package com.api.carros.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    // Chave secreta, usada para assinar e validar o token. Quem tem essa chave consegue validar o token, se a aplicação reiniciar a chave muda e tokens antigos expiram automaticamente.
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 86400000;

    // Cria um JWT para um usuário autenticado.
    public static String generateToken(String username) {
        return Jwts.builder() // inicia a construção do token
                .setSubject(username) // define o dono do token
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Define quando o token expira
                .signWith(key, SignatureAlgorithm.HS256) // Assina o token com a chave secreta
                .compact(); // Gera o token final (String)
    }

    // Descobrir quem é o usuário
    public static String extractUsername(String token) {
        return Jwts.parserBuilder() // Cria o parser de JWT
                    .setSigningKey(key) // Informa qual chave usar para validar a assinatura.
                    .build().parseClaimsJws(token) // Valida a assinatura do token, Verifica se o token foi adulterado, Verifica se está expirado
                    .getBody().getSubject(); // Lê o sub (subject) e Retorna o username
    }

    // Verificar se o token: Não está expirado, Não foi alterado, Foi assinado com a chave correta.
    public static boolean validateToken(String token) {
        try {
            // Se não lançar exceção o token é válido.
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token); // interpreta o JWT, valida a assinatura e extrai os claims.
            return true;
        } catch (JwtException e) {
            // Qualquer problema:
            // Token expirado
            // Token inválido
            // Token adulterado
            return false;
        }
    }

}
