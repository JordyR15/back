package org.example.pruebaspring.specification;

import org.example.pruebaspring.dto.BuscarPeliculaPorNombreYSalaRequestDto;
import org.example.pruebaspring.entity.Pelicula;
import org.example.pruebaspring.entity.PeliculaSalacine;
import org.example.pruebaspring.entity.SalaCine;
import org.springframework.data.jpa.domain.Specification;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class PeliculaSpecifications {

    public static Specification<PeliculaSalacine> build(BuscarPeliculaPorNombreYSalaRequestDto request) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            Join<PeliculaSalacine, Pelicula> peliculaJoin = root.join("pelicula");
            Join<PeliculaSalacine, SalaCine> salaJoin = root.join("salaCine");

            // --- Filtros base para registros activos ---
            predicates.add(criteriaBuilder.isTrue(peliculaJoin.get("activo")));
            predicates.add(criteriaBuilder.isTrue(salaJoin.get("activo")));

            // --- Filtro dinámico por nombre de película ---
            if (request.getNombrePelicula() != null && !request.getNombrePelicula().trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                    criteriaBuilder.lower(peliculaJoin.get("nombre")),
                    "%" + request.getNombrePelicula().toLowerCase() + "%"
                ));
            }

            // --- Filtro dinámico por ID de sala ---
            if (request.getIdSala() != null && request.getIdSala() != 0) {
                predicates.add(criteriaBuilder.equal(salaJoin.get("id"), request.getIdSala()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
