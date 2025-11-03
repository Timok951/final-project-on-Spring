/*
package com.example.databasework.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenUtil {

    private static final Logger logger = LoggerFactory.getLogger(JwtTokenUtil.class);

    private static final String SECRET = "bXlTdXBlclNlY3JldEtleUZvckpXVDEyMzQ1Njc4OTAxMjM0NTY3ODkwMTIzNDU2Nzg5MDEyMzQ1Njc4OTAxMjM0NTY3ODkw";

    private static final int EXPIRATION_MS = 86400000; // 24 часа

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        logger.info("Инициализация JWT ключа...");
        byte[] keyBytes = Base64.getDecoder().decode(SECRET);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        logger.info("JWT КЛЮЧ ХАРДКОД: {} байт ({} бит)", keyBytes.length, keyBytes.length * 8);
    }

    public String generateToken(String username) {
        String token = Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(secretKey)
                .compact();

        logger.info("Сгенерирован JWT для пользователя {}: {}", username, token);
        return token;
    }

    public String getUsernameFromToken(String token) {
        try {
            String username = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            logger.debug("Извлечён username из JWT: {}", username);
            return username;
        } catch (ExpiredJwtException e) {
            logger.warn("JWT истёк при попытке извлечь username: {}", e.getMessage());
        } catch (JwtException e) {
            logger.warn("Ошибка при извлечении username из JWT: {}", e.getMessage());
        }
        return null;
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            logger.debug("JWT валиден");
            return true;
        } catch (ExpiredJwtException e) {
            logger.warn("JWT истёк: {}", e.getMessage());
        } catch (JwtException e) {
            logger.warn("JWT недействителен: {}", e.getMessage());
        }
        return false;
    }

    public int getExpirationMs() {
        return EXPIRATION_MS;
    }
}
*/