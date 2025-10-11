package com.qk.management.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;

/**
 * @author ZLJ
 * @date 2025/10/11 10:03
 * @Description
 */
public class JwtTests {
    @Test
    public void testGenerateToken() {
        String jwt = Jwts.builder()
                .setId("666")
                .setSubject("张三")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(SignatureAlgorithm.HS256, "qkqkqkqkqkqk")
                .compact();
        System.out.println(jwt);
    }
    @Test
    public void testParseToken() {
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJqdGkiOiI2NjYiLCJzdWIiOiLlvKDkuIkiLCJpYXQiOjE3NjAxNDkzMDEsImV4cCI6MTc2MDIzNTcwMX0.C4zoETSzMFKEVXdnnRi_-IQ6HZAhifdfjjYmXXcstJ8";
        Claims claims = Jwts.parser().setSigningKey("qkqkqkqkqkqk").parseClaimsJws(token).getBody();
        System.out.println(claims.getId());
        System.out.println(claims.getSubject());
        System.out.println(claims.getIssuedAt());
        System.out.println(claims.getExpiration());
    }
}
