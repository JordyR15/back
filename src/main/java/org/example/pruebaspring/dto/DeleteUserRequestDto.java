package org.example.pruebaspring.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;

@Getter
@Setter
public class DeleteUserRequestDto {
    @NotNull(message = "El ID del usuario no puede ser nulo")
    private Long id;
}
