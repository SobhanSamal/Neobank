package com.neobank360.config;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Component
public class JwtUtil {

    private static final long EXP_MS = 24 * 60 * 60 * 1000L;

    private final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "neobank-secret-key-neobank-secret-key".getBytes()
            );

    private final JwtParser parser = Jwts.parserBuilder()
            .setSigningKey(SECRET_KEY)
            .setAllowedClockSkewSeconds(60)
            .build();

    public String generateToken(Map<String, Object> claims, String subject) {

        claims.putIfAbsent("jti", UUID.randomUUID().toString());
        long now = System.currentTimeMillis();

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + EXP_MS))
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean isTokenValid(String token) {
        try {
            parser.parseClaimsJws(token);
            return true;
        }
        catch (ExpiredJwtException e) {
            return false;
        }
        catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public Claims extractAllClaims(String token) {
        return parser.parseClaimsJws(token).getBody();
    }

    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Instant extractExpiryInstant(String token) {
        return extractAllClaims(token).getExpiration().toInstant();
    }
}
