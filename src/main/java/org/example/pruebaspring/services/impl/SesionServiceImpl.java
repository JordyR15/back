package org.example.pruebaspring.services.impl;

import org.example.pruebaspring.dto.ForgotPasswordRequestDto;
import org.example.pruebaspring.dto.LoginRequestDto;
import org.example.pruebaspring.dto.LoginResponseDto;
import org.example.pruebaspring.dto.ResetPasswordRequestDto;
import org.example.pruebaspring.entity.User;
import org.example.pruebaspring.exception.InvalidTokenException;
import org.example.pruebaspring.exception.ResourceNotFoundException;
import org.example.pruebaspring.repository.UserRepository;
import org.example.pruebaspring.services.IEmailService;
import org.example.pruebaspring.services.ISesionService;
import org.example.pruebaspring.util.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SesionServiceImpl implements ISesionService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private IEmailService emailService;

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        User user = userRepository.findByUsername(loginRequestDto.getUsername())
                .orElseThrow(() -> new IllegalStateException("Usuario no encontrado después de una autenticación exitosa."));

        String jwtToken = jwtService.generateToken(user);

        List<String> roles = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return new LoginResponseDto(jwtToken, user.getUsername(), roles);
    }

    @Override
    public void logout(String sessionToken) {
        throw new UnsupportedOperationException("El logout se gestiona en el cliente para la autenticación JWT.");
    }

    @Override
    public void resetPassword(ResetPasswordRequestDto requestDto) {
        User user = userRepository.findByResetToken(requestDto.getToken())
                .orElseThrow(() -> new ResourceNotFoundException("Token de reseteo inválido o no encontrado."));

        if (user.getResetTokenExpiry().isBefore(OffsetDateTime.now())) {
            user.setResetToken(null);
            user.setResetTokenExpiry(null);
            userRepository.save(user);
            throw new InvalidTokenException("El token de reseteo ha expirado.");
        }

        user.setPasswordHash(passwordEncoder.encode(requestDto.getNewPassword()));

        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        userRepository.save(user);
    }

    @Override
    public void forgotPassword(ForgotPasswordRequestDto requestDto) {
        userRepository.findByPersonEmail(requestDto.getEmail())
                .ifPresent(user -> {
                    String token = UUID.randomUUID().toString();
                    user.setResetToken(token);
                    user.setResetTokenExpiry(OffsetDateTime.now().plusHours(1));
                    userRepository.save(user);

                    emailService.sendPasswordResetEmail(user.getPerson().getEmail(), token);
                });
    }

}
