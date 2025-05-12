package xyz.alexandrit.bankapidemo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xyz.alexandrit.bankapidemo.dto.AuthenticationResponseDTO;
import xyz.alexandrit.bankapidemo.dto.RefreshTokenRequestDTO;
import xyz.alexandrit.bankapidemo.dto.SignInRequestDTO;
import xyz.alexandrit.bankapidemo.dto.SignUpRequestDTO;
import xyz.alexandrit.bankapidemo.service.UserService;

import javax.naming.AuthenticationException;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/sign-in")
    public ResponseEntity<AuthenticationResponseDTO> singIn(@RequestBody SignInRequestDTO signInRequestDTO) {
        try {
            AuthenticationResponseDTO authenticationResponseDTO = userService.singIn(signInRequestDTO);
            return ResponseEntity.ok(authenticationResponseDTO);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }
    @PostMapping("/sign-up")
    public ResponseEntity<AuthenticationResponseDTO> singUp(@RequestBody SignUpRequestDTO signUpRequestDTO) {
        try {
            AuthenticationResponseDTO authenticationResponseDTO = userService.signUp(signUpRequestDTO);
            return ResponseEntity.ok(authenticationResponseDTO);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponseDTO> refresh(@RequestBody RefreshTokenRequestDTO refreshTokenRequestDTO) throws Exception {
        try {
            AuthenticationResponseDTO authenticationResponseDTO = userService.refreshToken(refreshTokenRequestDTO);
            return ResponseEntity.ok(authenticationResponseDTO);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }
    }
}
