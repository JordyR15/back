package org.example.pruebaspring.services.impl;

import org.example.pruebaspring.dto.*;
import org.example.pruebaspring.entity.Pelicula;
import org.example.pruebaspring.entity.PeliculaSalacine;
import org.example.pruebaspring.entity.PeliculaSalacineId;
import org.example.pruebaspring.entity.SalaCine;
import org.example.pruebaspring.exception.ResourceNotFoundException;
import org.example.pruebaspring.repository.PeliculaRepository;
import org.example.pruebaspring.repository.PeliculaSalacineRepository;
import org.example.pruebaspring.repository.SalaCineRepository;
import org.example.pruebaspring.services.IPeliculaService;
import org.example.pruebaspring.specification.PeliculaSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PeliculaServiceImpl implements IPeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Autowired
    private SalaCineRepository salaCineRepository;

    @Autowired
    private PeliculaSalacineRepository peliculaSalacineRepository;

    @Override
    public Pelicula createPelicula(CreatePeliculaRequestDto requestDto) {
        Pelicula pelicula = new Pelicula();
        pelicula.setNombre(requestDto.getNombre());
        pelicula.setDuracion(requestDto.getDuracion());
        return peliculaRepository.save(pelicula);
    }

    @Override
    public List<Pelicula> getAllPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public Optional<Pelicula> updatePelicula(UpdatePeliculaRequestDto requestDto) {
        Pelicula peliculaExistente = peliculaRepository.findById(requestDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la película con el ID: " + requestDto.getId()));

        peliculaExistente.setNombre(requestDto.getNombre());
        peliculaExistente.setDuracion(requestDto.getDuracion());
        return Optional.of(peliculaRepository.save(peliculaExistente));
    }

    @Override
    public boolean deletePelicula(DeletePeliculaRequestDto requestDto) {
        if (!peliculaRepository.existsById(requestDto.getId())) {
            throw new ResourceNotFoundException("No se encontró la película con el ID: " + requestDto.getId());
        }
        peliculaRepository.deleteById(requestDto.getId());
        return true;
    }

    @Override
    public List<PeliculaSalaResponseDto> buscarPeliculaPorNombreYSala(BuscarPeliculaPorNombreYSalaRequestDto requestDto) {
        Specification<PeliculaSalacine> spec = PeliculaSpecifications.build(requestDto);
        List<PeliculaSalacine> resultados = peliculaSalacineRepository.findAll(spec);

        return resultados.stream()
                .map(asignacion -> new PeliculaSalaResponseDto(
                        asignacion.getPelicula().getId(),
                        asignacion.getPelicula().getNombre(),
                        asignacion.getPelicula().getDuracion(),
                        asignacion.getFechaPublicacion(),
                        asignacion.getSalaCine().getId(),
                        asignacion.getSalaCine().getNombre()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public PeliculaSalacine asignarPeliculaASala(AsignarPeliculaSalaRequestDto requestDto) {
        Pelicula pelicula = peliculaRepository.findById(requestDto.getPeliculaId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la película con el ID: " + requestDto.getPeliculaId()));
        SalaCine salaCine = salaCineRepository.findById(requestDto.getSalaCineId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la sala de cine con el ID: " + requestDto.getSalaCineId()));
        PeliculaSalacineId peliculaSalacineId = new PeliculaSalacineId();
        peliculaSalacineId.setPeliculaId(pelicula.getId());
        peliculaSalacineId.setSalaCineId(salaCine.getId());
        PeliculaSalacine asignacion = new PeliculaSalacine();
        asignacion.setId(peliculaSalacineId);
        asignacion.setPelicula(pelicula);
        asignacion.setSalaCine(salaCine);
        asignacion.setFechaPublicacion(requestDto.getFechaPublicacion());
        asignacion.setFechaFin(requestDto.getFechaFin());
        return peliculaSalacineRepository.save(asignacion);
    }

    @Override
    public PeliculasPorFechaResponseDto buscarPorFechaPublicacion(BuscarPorFechaRequestDto requestDto) {
        List<PeliculaSalacine> asignaciones = peliculaSalacineRepository.findByFechaPublicacion(requestDto.getFechaPublicacion());

        List<Pelicula> peliculas = asignaciones.stream()
                .map(PeliculaSalacine::getPelicula)
                .distinct()
                .collect(Collectors.toList());

        PeliculasPorFechaResponseDto response = new PeliculasPorFechaResponseDto();
        response.setCantidad(peliculas.size());
        response.setPeliculas(peliculas);
        return response;
    }
}
