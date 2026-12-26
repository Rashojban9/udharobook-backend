package com.rashoj.udharobook_backend.jwtConfig;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
    private final SecretKey key;
    private final long EXPIRATION_TIME = 864_000_000;
    public  JwtUtils(@Value("${jwt.secret}") String key) {
        this.key = Keys.hmacShaKeyFor(key.getBytes());
    }
    public String generateToken(String email){
        return Jwts.builder().subject(email).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) .signWith(key) .compact();
    }
    public Date getExpiration(String token){
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getBody().getExpiration();
    }
    public String getUsername(String token){
        return Jwts.parser().verifyWith(key).build().parseClaimsJws(token).getBody().getSubject();
    }

}
