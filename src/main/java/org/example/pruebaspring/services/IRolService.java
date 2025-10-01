package org.example.pruebaspring.services;

import org.example.pruebaspring.dto.RoleListRequestDto;
import org.example.pruebaspring.dto.RoleResponseDto;
import java.util.List;

public interface IRolService {
    List<RoleResponseDto> getAllRoles(RoleListRequestDto requestDto);
}