package com.abc.SpringSecurityExample.PracticeSecurity;

import com.abc.SpringSecurityExample.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class PracticeJwtUtil {

    @Value("${app.jwt.secret}")
    private String SECRET_KEY;

    @Value("${app.jwt.expiration}")
    private long EXPIRATION_TIME;

    private Key getSingingKey(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET_KEY));
    }

    public String generateTokenFromUsername(User user){
        final Claims claims = Jwts.claims().setSubject(user.getUserName());

        claims.put("roles: ", user.getRoles().stream().map(role->role.getRoleName()));
        claims.put("email: ", user.getEmail());

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(getSingingKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token){
         try {
             Jwts.parserBuilder()
                     .setSigningKey(getSingingKey())
                     .build()
                     .parseClaimsJws(token);
             return true;
         }catch (JwtException | IllegalArgumentException e){
             return false;
         }

    }

    public String extractUsername(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSingingKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        } catch (JwtException e) {
            throw new RuntimeException("Invalid JWT token");
        }
    }



}
