package org.example.pruebaspring.repository;

import org.example.pruebaspring.entity.PeliculaSalacine;
import org.example.pruebaspring.entity.PeliculaSalacineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PeliculaSalacineRepository extends JpaRepository<PeliculaSalacine, PeliculaSalacineId>, JpaSpecificationExecutor<PeliculaSalacine> {
   List<PeliculaSalacine> findByFechaPublicacion(LocalDate fechaPublicacion);
}
