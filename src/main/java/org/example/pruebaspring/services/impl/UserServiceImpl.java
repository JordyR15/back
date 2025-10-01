package org.example.pruebaspring.services.impl;

import org.example.pruebaspring.dto.CreateUserRequestDto;
import org.example.pruebaspring.dto.DeleteUserRequestDto;
import org.example.pruebaspring.dto.ListUserRequestDto;
import org.example.pruebaspring.dto.UserListResponseDto;
import org.example.pruebaspring.entity.*;
import org.example.pruebaspring.exception.DuplicateResourceException;
import org.example.pruebaspring.exception.ResourceNotFoundException;
import org.example.pruebaspring.repository.*;
import org.example.pruebaspring.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void createUser(CreateUserRequestDto requestDto) {
        if (userRepository.findByUsername(requestDto.getUsername()).isPresent()) {
            throw new DuplicateResourceException("El nombre de usuario ya está en uso: " + requestDto.getUsername());
        }
        if (personRepository.findByEmail(requestDto.getEmail()).isPresent()) {
            throw new DuplicateResourceException("El email ya está en uso: " + requestDto.getEmail());
        }

        Person person = new Person();
        person.setFirstName(requestDto.getFirstName());
        person.setLastName(requestDto.getLastName());
        person.setEmail(requestDto.getEmail());
        person.setCreatedAt(OffsetDateTime.now());
        Person savedPerson = personRepository.save(person);

        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setPasswordHash(passwordEncoder.encode(requestDto.getPassword()));
        user.setPerson(savedPerson);
        User savedUser = userRepository.save(user);

        Role role = rolRepository.findById(requestDto.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado con ID: " + requestDto.getRoleId()));

        UserRole userRole = new UserRole();
        UserRoleId userRoleId = new UserRoleId();
        userRoleId.setUserId(savedUser.getId());
        userRoleId.setRoleId(role.getId());
        userRole.setId(userRoleId);
        userRole.setUser(savedUser);
        userRole.setRole(role);

        userRoleRepository.save(userRole);
    }

    @Override
    public List<UserListResponseDto> listUsers(ListUserRequestDto requestDto) {
        return userRepository.findAll()
                .stream()
                .map(user -> {
                    String email = user.getPerson() != null ? user.getPerson().getEmail() : null;
                    String fullName = user.getPerson() != null ? user.getPerson().getFirstName() + " " + user.getPerson().getLastName() : null;

                    List<String> roleNames = user.getUserRoles() != null ? user.getUserRoles().stream()
                            .map(userRole -> userRole.getRole() != null ? userRole.getRole().getName() : null)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList()) : Collections.emptyList();

                    return new UserListResponseDto(
                            user.getId().intValue(),
                            user.getUsername(),
                            email,
                            fullName,
                            roleNames
                    );
                })
                .collect(Collectors.toList());
    }

    @Override
    public void deleteUser(DeleteUserRequestDto requestDto) {
        if (!userRepository.existsById(requestDto.getId())) {
            throw new ResourceNotFoundException("No se encontró el usuario con el ID: " + requestDto.getId());
        }
        userRepository.deleteById(requestDto.getId());
    }
}