package org.example.pruebaspring.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class BuscarPeliculaPorNombreYSalaRequestDto {
    @NotBlank(message = "El nombre de la película no puede estar vacío")
    private String nombrePelicula;
    @NotNull(message = "El ID de la sala no puede ser nulo")
    private Integer idSala;
}
