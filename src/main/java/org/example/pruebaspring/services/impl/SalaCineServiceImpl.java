package org.example.pruebaspring.services.impl;

import org.example.pruebaspring.dto.BuscarPorNombreSalaRequestDto;
import org.example.pruebaspring.dto.CreateSalaCineRequestDto;
import org.example.pruebaspring.dto.DeleteSalaCineRequestDto;
import org.example.pruebaspring.dto.UpdateSalaCineRequestDto;
import org.example.pruebaspring.entity.Pelicula;
import org.example.pruebaspring.entity.SalaCine;
import org.example.pruebaspring.exception.ResourceNotFoundException;
import org.example.pruebaspring.repository.SalaCineRepository;
import org.example.pruebaspring.services.ISalaCineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalaCineServiceImpl implements ISalaCineService {

    @Autowired
    private SalaCineRepository salaCineRepository;

    @Override
    public SalaCine createSalaCine(CreateSalaCineRequestDto requestDto) {
        SalaCine salaCine = new SalaCine();
        salaCine.setNombre(requestDto.getNombre());
        return salaCineRepository.save(salaCine);
    }

    @Override
    public List<SalaCine> getAllSalas() {
        return salaCineRepository.findAll();
    }

    @Override
    public void deleteSalaCine(DeleteSalaCineRequestDto requestDto) {
        if (!salaCineRepository.existsById(requestDto.getId())) {
            throw new ResourceNotFoundException("No se encontró la sala de cine con el ID: " + requestDto.getId());
        }
        salaCineRepository.deleteById(requestDto.getId());
    }

    @Override
    public SalaCine updateSalaCine(UpdateSalaCineRequestDto requestDto) {
        SalaCine salaExistente = salaCineRepository.findById(requestDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la sala de cine con el ID: " + requestDto.getId()));

        salaExistente.setNombre(requestDto.getNombre());
        return salaCineRepository.save(salaExistente);
    }

    @Override
    public List<Pelicula> buscarPeliculasPorNombreSala(BuscarPorNombreSalaRequestDto requestDto) {
        SalaCine sala = salaCineRepository.findByNombreIgnoreCase(requestDto.getNombreSala())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la sala con el nombre: " + requestDto.getNombreSala()));

        return sala.getPeliculaSalacines().stream()
                .map(asignacion -> asignacion.getPelicula())
                .distinct()
                .collect(Collectors.toList());
    }
}