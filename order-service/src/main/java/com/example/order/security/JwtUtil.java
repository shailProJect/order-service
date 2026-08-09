package com.example.order.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    // Must match the secret used by auth-service.
    private static final String SECRET = "practice-jwt-secret-key-please-change-in-real-projects-123456";
    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes());

    public boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(KEY)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
