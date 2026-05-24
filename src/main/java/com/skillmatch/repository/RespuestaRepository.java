package com.skillmatch.repository;

import com.skillmatch.model.entity.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    List<Respuesta> findByUserIdAndEvaluacionId(Long userId, Long evaluacionId);
    Optional<Respuesta> findByUserIdAndPreguntaId(Long userId, Long preguntaId);
    long countByUserIdAndEvaluacionIdAndEsCorrecta(Long userId, Long evaluacionId, Boolean esCorrecta);
    long countByUserIdAndEvaluacionId(Long userId, Long evaluacionId);
}