package org.example.pruebaspring.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
public class UpdatePeliculaRequestDto {
    @NotNull(message = "El ID de la película no puede ser nulo")
    private Integer id;

    @NotBlank(message = "El nombre de la película no puede estar vacío")
    @Size(min = 5, message = "El nombre de la película debe tener al menos 5 caracteres")
    private String nombre;

    @Min(value = 30, message = "La duración debe ser de al menos 30 minutos")
    private Integer duracion;
}
