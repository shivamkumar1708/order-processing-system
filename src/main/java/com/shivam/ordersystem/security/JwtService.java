package com.shivam.ordersystem.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.lettuce.core.KeyScanArgs;
import org.springframework.stereotype.Service;

import java.util.Date;


@Service
public class JwtService {
    private final String SECRATE="my-secret-key-my-secret-key-my-secret-key";

    public String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+15*60*1000))
                .signWith(Keys.hmacShaKeyFor(SECRATE.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public  String extractUsername(String token){
        return getClaims(token).getSubject();
    }
    private Claims getClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(SECRATE.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public boolean isTokenValid(String token, String username) {
        return username.equals(extractUsername(token))
                && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
}
