package org.example.pruebaspring.controller;

import org.example.pruebaspring.dto.ForgotPasswordRequestDto;
import org.example.pruebaspring.dto.LoginRequestDto;
import org.example.pruebaspring.dto.LoginResponseDto;
import org.example.pruebaspring.dto.ResetPasswordRequestDto;
import org.example.pruebaspring.services.ISesionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class SesionController {

    @Autowired
    private ISesionService sesionService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto response = sesionService.login(loginRequestDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@Valid @RequestBody ForgotPasswordRequestDto requestDto) {
        sesionService.forgotPassword(requestDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Si su dirección de correo electrónico está en nuestra base de datos, recibirá un enlace para restablecer la contraseña.");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@Valid @RequestBody ResetPasswordRequestDto requestDto) {
        sesionService.resetPassword(requestDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Su contraseña ha sido actualizada exitosamente.");
        return ResponseEntity.ok(response);
    }
}
