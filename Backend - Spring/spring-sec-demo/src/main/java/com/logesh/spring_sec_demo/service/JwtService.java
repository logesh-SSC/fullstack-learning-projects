package com.logesh.spring_sec_demo.service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Base64;
import java.util.HashMap;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private String secretKey;

    public JwtService()
    {
        secretKey = generateSecretKey();
    }

    private String generateSecretKey() { 
        try
        {
            KeyGenerator kGen = KeyGenerator.getInstance("HmacSHA256");
            SecretKey sKey = kGen.generateKey();
            System.out.println("!!!---Generated Key ["+sKey+"] ---!!!");
            return Base64.getEncoder().encodeToString(sKey.getEncoded());
        }catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error Generate Key", e);
        }
    }

    @SuppressWarnings("deprecation")
    public String generateToken(String username)
    {
        HashMap<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))  
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*2))
                .signWith(getKey(),SignatureAlgorithm.HS256)
                .compact()  ;
    }
    
    private Key getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);   
    }

    public String extractUsername(String token) {
        return extractClaims(token, Claims::getSubject);
    }

    private <T> T extractClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build().parseClaimsJws(token).getBody();
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date(System.currentTimeMillis()));
    }

    private Date extractExpiration(String token) {
        return (Date) extractClaims(token, Claims::getExpiration);
    }
}
