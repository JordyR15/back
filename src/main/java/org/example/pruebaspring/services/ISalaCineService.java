package org.example.pruebaspring.services;

import org.example.pruebaspring.dto.BuscarPorNombreSalaRequestDto;
import org.example.pruebaspring.dto.CreateSalaCineRequestDto;
import org.example.pruebaspring.dto.DeleteSalaCineRequestDto;
import org.example.pruebaspring.dto.UpdateSalaCineRequestDto;
import org.example.pruebaspring.entity.Pelicula;
import org.example.pruebaspring.entity.SalaCine;

import java.util.List;

public interface ISalaCineService {
    SalaCine createSalaCine(CreateSalaCineRequestDto requestDto);

    List<SalaCine> getAllSalas();

    void deleteSalaCine(DeleteSalaCineRequestDto requestDto);

    SalaCine updateSalaCine(UpdateSalaCineRequestDto requestDto);

    List<Pelicula> buscarPeliculasPorNombreSala(BuscarPorNombreSalaRequestDto requestDto);
}