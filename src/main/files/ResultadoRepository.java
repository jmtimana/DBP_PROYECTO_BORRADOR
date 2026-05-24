package com.skillmatch.repository;

import com.skillmatch.model.entity.Resultado;
import com.skillmatch.model.enums.EstadoEvaluacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResultadoRepository extends JpaRepository<Resultado, Long> {

    Optional<Resultado> findByUserIdAndEvaluacionId(Long userId, Long evaluacionId);

    boolean existsByUserIdAndEvaluacionId(Long userId, Long evaluacionId);

    Page<Resultado> findByUserId(Long userId, Pageable pageable);

    List<Resultado> findByUserIdAndEstado(Long userId, EstadoEvaluacion estado);

    @Query("SELECT AVG(r.porcentaje) FROM Resultado r WHERE r.user.id = :userId AND r.estado = 'COMPLETADA'")
    Optional<Double> findAveragePorcentajeByUserId(@Param("userId") Long userId);
}
