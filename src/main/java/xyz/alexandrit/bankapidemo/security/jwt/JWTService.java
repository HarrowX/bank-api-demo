package xyz.alexandrit.bankapidemo.security.jwt;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import xyz.alexandrit.bankapidemo.dto.AuthenticationResponseDTO;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Slf4j
@Component
public class JWTService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.access-token-expiration-minutes}")
    private int accessTokenExpirationMinutes;

    @Value("${jwt.refresh-token-expiration-days}")
    private int refreshTokenExpirationDays;



    public AuthenticationResponseDTO generateAuthToken(String username) {
        AuthenticationResponseDTO dto = new AuthenticationResponseDTO();

        dto.setToken(generateJWTToken(username));
        dto.setRefreshToken(generateRefreshToken(username));

        return dto;
    }

    public AuthenticationResponseDTO refreshAuthToken(String username, String refreshToken) {

        AuthenticationResponseDTO dto = new AuthenticationResponseDTO();

        dto.setToken(generateJWTToken(username));
        dto.setRefreshToken(refreshToken);

        return dto;
    }

    private String generateJWTToken(String username) {
        Date expirationDate = Date.from(LocalDateTime.now().plusMinutes(30).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(username)
                .expiration(expirationDate)
                .signWith(getSecretKey())
                .compact();
    }

    private String generateRefreshToken(String username) {
        Date expirationDate = Date.from(LocalDateTime.now().plusDays(16).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(username)
                .expiration(expirationDate)
                .signWith(getSecretKey())
                .compact();
    }

    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage());
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parser()
                .verifyWith(getSecretKey()).build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
