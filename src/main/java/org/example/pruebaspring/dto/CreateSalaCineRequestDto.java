package org.example.pruebaspring.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
public class CreateSalaCineRequestDto {
    @NotBlank(message = "El nombre de la sala no puede estar vacío")
    @Size(min = 3, message = "El nombre de la sala debe tener al menos 3 caracteres")
    private String nombre;
}