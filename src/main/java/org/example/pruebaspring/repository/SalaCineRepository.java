package org.example.pruebaspring.repository;

import org.example.pruebaspring.entity.SalaCine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // <-- AÑADE ESTE IMPORT

@Repository
public interface SalaCineRepository extends JpaRepository<SalaCine, Integer> {
    Optional<SalaCine> findByNombreIgnoreCase(String nombre);
}