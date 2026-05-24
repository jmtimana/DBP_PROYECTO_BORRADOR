package com.skillmatch.repository;

import com.skillmatch.model.entity.Evaluacion;
import com.skillmatch.model.enums.Dificultad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long>, JpaSpecificationExecutor<Evaluacion> {

    Page<Evaluacion> findAllByActivaTrue(Pageable pageable);

    List<Evaluacion> findByDificultadAndActivaTrue(Dificultad dificultad);

    @Query("SELECT e FROM Evaluacion e JOIN e.habilidades h WHERE h.id = :habilidadId AND e.activa = true")
    List<Evaluacion> findActiveByHabilidadId(@Param("habilidadId") Long habilidadId);
}
