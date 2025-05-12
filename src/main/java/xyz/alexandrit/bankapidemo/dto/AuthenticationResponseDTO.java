package xyz.alexandrit.bankapidemo.dto;

import lombok.Data;

@Data
public class AuthenticationResponseDTO {
    private String token;
    private String refreshToken;
}
