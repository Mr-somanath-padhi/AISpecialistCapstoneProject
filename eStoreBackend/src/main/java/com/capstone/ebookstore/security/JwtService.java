package com.capstone.ebookstore.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private SecretKey key;

    @PostConstruct
    public void init() {

        key =
                Keys.hmacShaKeyFor(
                        secret.getBytes()
                );
    }

    public String generateToken(
            String email) {

        return Jwts.builder()

                .subject(email)

                .issuedAt(
                        new Date()
                )

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + expiration
                        )
                )

                .signWith(key)

                .compact();
    }

    public String extractUsername(
            String token) {

        return getClaims(token)
                .getSubject();
    }

    public boolean isTokenValid(
            String token,
            String email) {

        String extracted =
                extractUsername(token);

        return extracted.equals(email)
                &&
                !isExpired(token);
    }

    private boolean isExpired(
            String token) {

        return getClaims(token)
                .getExpiration()
                .before(
                        new Date()
                );
    }

    private Claims getClaims(
            String token) {

        return Jwts.parser()

                .verifyWith(key)

                .build()

                .parseSignedClaims(token)

                .getPayload();
    }
}