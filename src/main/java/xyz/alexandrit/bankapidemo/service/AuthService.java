package xyz.alexandrit.bankapidemo.service;

import xyz.alexandrit.bankapidemo.dto.*;

import javax.naming.AuthenticationException;

public interface AuthService {
    AuthenticationResponseDTO singIn(SignInRequestDTO signInRequestDTO) throws AuthenticationException;
    AuthenticationResponseDTO signUp(SignUpRequestDTO signUpRequestDTO) throws AuthenticationException;
    AuthenticationResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO) throws AuthenticationException;
}
