package org.example.pruebaspring.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class DeleteSalaCineRequestDto {
    @NotNull(message = "El ID de la sala no puede ser nulo")
    private Integer id;
}
