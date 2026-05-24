package com.skillmatch.repository;

import com.skillmatch.model.entity.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {

    List<Respuesta> findByUserIdAndEvaluacionId(Long userId, Long evaluacionId);

    Optional<Respuesta> findByUserIdAndPreguntaId(Long userId, Long preguntaId);

    @Query("SELECT COUNT(r) FROM Respuesta r WHERE r.user.id = :userId AND r.evaluacion.id = :evaluacionId AND r.esCorrecta = true")
    int countCorrectasByUserAndEvaluacion(@Param("userId") Long userId, @Param("evaluacionId") Long evaluacionId);

    int countByUserIdAndPreguntaId(Long userId, Long preguntaId);
}
