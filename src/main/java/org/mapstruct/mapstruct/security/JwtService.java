package org.mapstruct.mapstruct.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtService {
    private final String SECRET = "minha-chave-super-secreta-123456789";
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String gerarToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+10_000_00
                ))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    public String extrairEmail(String token) {
        return JWT.require(Algorithm.HMAC256(SECRET))
                .build()
                .verify(token)
                .getSubject(); // O subject geralmente guarda o e-mail
    }
    public boolean tokenValido(String token){
        try {
            extrairEmail(token);
            return true;
        } catch (Exception e) {
            return false;
        }


    }

}
