package com.formation.qa.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {
    private final Key key;
    private final long expirationSeconds;
    public JwtService(@Value("${spring.jwt.secret}") String secret,
                      @Value("${spring.jwt.expiration-ms}") long expirationSeconds){
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationSeconds = expirationSeconds;
    }
    public String generate(String subject, Map<String,Object> claims){
        Instant now = Instant.now();
        return Jwts.builder()
                .subject(subject)
                .claims(claims)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(expirationSeconds)))
                .signWith(key)
                .compact();
    }
    public Jws<Claims> parse(String token){
        return Jwts.parser().verifyWith((SecretKey) key).build().parseSignedClaims(token);
    }
}
