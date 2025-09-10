package xyz.alexandrit.bankapidemo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import xyz.alexandrit.bankapidemo.dto.*;
import xyz.alexandrit.bankapidemo.entity.User;
import xyz.alexandrit.bankapidemo.enums.UserRoles;
import xyz.alexandrit.bankapidemo.repository.UserRepository;
import xyz.alexandrit.bankapidemo.security.jwt.JWTService;
import xyz.alexandrit.bankapidemo.service.AuthService;

import javax.naming.AuthenticationException;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JWTService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationResponseDTO singIn(SignInRequestDTO signInRequestDTO) throws AuthenticationException {
        User user = userRepository.findByUsername(signInRequestDTO.getUsername())
                .orElseThrow(() -> new AuthenticationException("Invalid username"));
        if (!passwordEncoder.matches(signInRequestDTO.getPassword(), user.getPassword())){
            throw new AuthenticationException("Invalid password");
        }
        return jwtService.generateAuthToken(user.getUsername(), List.of(new SimpleGrantedAuthority(user.getRole().getAuthority())));
    }

    @Override
    public AuthenticationResponseDTO signUp(SignUpRequestDTO signUpRequestDTO) throws AuthenticationException {
        if (userRepository.existsUsersByUsername(signUpRequestDTO.getUsername())) {
            throw new AuthenticationException("Username is already in use");
        }
        User user = new User();
        user.setUsername(signUpRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(signUpRequestDTO.getPassword()));
        user.setRole(UserRoles.ROLE_USER);

        userRepository.save(user);

        return jwtService.generateAuthToken(user.getUsername(), List.of(new SimpleGrantedAuthority(user.getRole().getAuthority())));
    }

    @Override
    public AuthenticationResponseDTO refreshToken(RefreshTokenRequestDTO refreshTokenRequestDTO) throws AuthenticationException {
        String refreshToken = refreshTokenRequestDTO.getRefreshToken();
        if (refreshToken == null || !jwtService.validateToken(refreshToken)) {
            throw new  AuthenticationException("Invalid refresh token");
        }
        var username = jwtService.getUsernameFromToken(refreshToken);
        return jwtService.refreshAuthToken(username, jwtService.getAuthoritiesFromToken(refreshToken), refreshToken);
    }

}
