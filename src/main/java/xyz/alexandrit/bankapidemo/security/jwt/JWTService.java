package xyz.alexandrit.bankapidemo.security.jwt;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import xyz.alexandrit.bankapidemo.dto.AuthenticationResponseDTO;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Slf4j
@Component
public class JWTService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.access-token-expiration-minutes}")
    private int accessTokenExpirationMinutes;

    @Value("${jwt.refresh-token-expiration-days}")
    private int refreshTokenExpirationDays;



    public AuthenticationResponseDTO generateAuthToken(String username, List<SimpleGrantedAuthority> authorities) {
        AuthenticationResponseDTO dto = new AuthenticationResponseDTO();

        dto.setToken(generateJWTToken(username, authorities));
        dto.setRefreshToken(generateRefreshToken(username, authorities));

        return dto;
    }

    public AuthenticationResponseDTO refreshAuthToken(String username, List<SimpleGrantedAuthority> authorities, String refreshToken) {

        AuthenticationResponseDTO dto = new AuthenticationResponseDTO();

        dto.setToken(generateJWTToken(username, authorities));
        dto.setRefreshToken(generateRefreshToken(username, authorities));

        return dto;
    }

    private String generateJWTToken(String username, List<SimpleGrantedAuthority> authorities) {
        Date expirationDate = Date.from(LocalDateTime.now().plusMinutes(30).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(username)
                .claim("authorities", authorities.stream().map(GrantedAuthority::getAuthority).toList())
                .expiration(expirationDate)
                .signWith(getSecretKey())
                .compact();
    }

    private String generateRefreshToken(String username, List<SimpleGrantedAuthority> authorities) {
        Date expirationDate = Date.from(LocalDateTime.now().plusDays(16).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .subject(username)
                .claim("authorities", authorities.stream().map(GrantedAuthority::getAuthority).toList())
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
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public List<SimpleGrantedAuthority> getAuthoritiesFromToken(String token) {
        Jws<Claims> jws = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token);

        Claims claims = jws.getPayload();

        Object authoritiesClaim = claims.get("authorities");

        if (authoritiesClaim instanceof List<?>) {
            @SuppressWarnings("unchecked")
            List<String> authorityStrings = (List<String>) authoritiesClaim;

            return authorityStrings.stream()
                    .map(SimpleGrantedAuthority::new)
                    .toList();
        }

        return List.of();
    }
}
