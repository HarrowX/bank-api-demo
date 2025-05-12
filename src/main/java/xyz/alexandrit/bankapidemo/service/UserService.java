package xyz.alexandrit.bankapidemo.service;

import org.springframework.data.crossstore.ChangeSetPersister;
import xyz.alexandrit.bankapidemo.dto.*;

import javax.naming.AuthenticationException;

public interface UserService {
    AuthenticationResponseDTO singIn(SignInRequestDTO signInRequestDTO) throws AuthenticationException;
    AuthenticationResponseDTO signUp(SignUpRequestDTO signUpRequestDTO) throws AuthenticationException;
    AuthenticationResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO) throws AuthenticationException;
    UserResponseDTO getUserById(Long id);
}
