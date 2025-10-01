package org.example.pruebaspring.controller;

import org.example.pruebaspring.dto.CreateUserRequestDto;
import org.example.pruebaspring.dto.DeleteUserRequestDto;
import org.example.pruebaspring.dto.ListUserRequestDto;
import org.example.pruebaspring.dto.UserListResponseDto;
import org.example.pruebaspring.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping
    public ResponseEntity<Map<String, String>> createUser(@Valid @RequestBody CreateUserRequestDto createUserRequestDto) {
        userService.createUser(createUserRequestDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Usuario creado exitosamente.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/list")
    public ResponseEntity<List<UserListResponseDto>> listAllUsers(@RequestBody(required = false) ListUserRequestDto requestDto) {
        List<UserListResponseDto> users = userService.listUsers(requestDto);
        return ResponseEntity.ok(users);
    }

    @PostMapping("/delete")
    public ResponseEntity<Map<String, String>> deleteUser(@Valid @RequestBody DeleteUserRequestDto requestDto) {
        userService.deleteUser(requestDto);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Usuario eliminado exitosamente.");
        return ResponseEntity.ok(response);
    }
}
