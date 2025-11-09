package com.smgraphics.e_commerce_backend_API.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    private final String secretKey = "ThisIsAVeryLongSecretKeyThatIsAtLeast64BytesLongForHS512Algorithm!!";

 private static final long EXPIRATION_TIME = 60 * 60 * 1000; // 1 hour
 public String extractUsername(String token) {
        try {
            return getClaimsFromToken(token).getSubject();
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid token", e);
        }
    }
    
    public Date extractExpiration(String token) {
        try {
            return getClaimsFromToken(token).getExpiration();
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid token", e);
        }
    }
    
    private Claims getClaimsFromToken(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            throw new IllegalArgumentException("Token expired", e);
        } catch (MalformedJwtException e) {
            throw new IllegalArgumentException("Invalid token format", e);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid token", e);
        }
    }
    
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    
// Use it by converting to bytes
public String generateToken(String email) {
    return Jwts.builder()
            .setSubject(email)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .signWith( // Use the .signWith() that takes a Key object
                Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)),
                SignatureAlgorithm.HS512
            )
            .compact();
}
    
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}