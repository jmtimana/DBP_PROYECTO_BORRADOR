package com.skillmatch.repository;

import com.skillmatch.model.entity.Habilidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface HabilidadRepository extends JpaRepository<Habilidad, Long> {

    Optional<Habilidad> findByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCase(String nombre);

    Set<Habilidad> findByIdIn(Set<Long> ids);
}
