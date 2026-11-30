package com.example.nextjwt_server.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
    private  final SecretKey secretKey;
    private  final  long expiration;

    public  JwtUtil(@Value("${jwt.secret}") String secret ,
                    @Value("${jwt.expiration}") long expiration){
        this.secretKey  = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return  false;
        }
    }

    public String getEmail(String token) {
       return  Jwts.parser().verifyWith(secretKey).build()
               .parseSignedClaims(token).getPayload().getSubject();
    }
    //로그인 성공 시 토큰 생성
    public String createToken(String email, String role) {
     return  Jwts.builder()
             .subject(email)
             .claim("role", role)
             .issuedAt(new Date())
             .expiration(new Date(System.currentTimeMillis() + expiration))
             .signWith(secretKey)
             .compact();
    }
}
