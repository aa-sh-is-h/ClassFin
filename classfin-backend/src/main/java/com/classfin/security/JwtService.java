package com.classfin.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final Long jwtExpirationMs;

    public JwtService(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.expiration-ms}") Long jwtExpirationMs
    ){
        byte[] keyBites = Decoders.BASE64.decode(secret);
        this.secretKey = Keys.hmacShaKeyFor(keyBites);
        this.jwtExpirationMs = jwtExpirationMs;
    }

    // Generate Jwt Token
    public String generateToken(UserDetails userDetails){
        Date issuedAt = new Date();
        Date expiration = new Date( issuedAt.getTime() + jwtExpirationMs );

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(issuedAt)
                .expiration(expiration)
                .signWith(secretKey)
                .compact();
    }

    // Extract username from Jwt Token
    public String extractUsername(String token){
        return extractAllClaims(token).getSubject();
    }

    // Validate Jwt Token
    public boolean isTokenValid(String token, UserDetails userDetails){

        String username = extractUsername(token);
        return username.equals(userDetails.getUsername());
    }

    // Extract all Jwt Claims
    public Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Return token expiration in seconds
    public Long getExpirationSeconds() {
        return jwtExpirationMs / 1000;
    }
}
