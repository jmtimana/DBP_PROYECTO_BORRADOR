package com.skillmatch.repository;

import com.skillmatch.model.entity.Resultado;
import com.skillmatch.model.enums.EstadoEvaluacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ResultadoRepository extends JpaRepository<Resultado, Long> {
    Page<Resultado> findByUserId(Long userId, Pageable pageable);
    Optional<Resultado> findByUserIdAndEvaluacionIdAndEstado(Long userId, Long evaluacionId, EstadoEvaluacion estado);
    boolean existsByUserIdAndEvaluacionIdAndEstado(Long userId, Long evaluacionId, EstadoEvaluacion estado);
}