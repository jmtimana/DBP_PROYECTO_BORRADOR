package com.skillmatch.model.entity;

import com.skillmatch.model.enums.EstadoEvaluacion;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "resultados", indexes = {
        @Index(name = "idx_resultados_user_id", columnList = "user_id"),
        @Index(name = "idx_resultados_evaluacion_id", columnList = "evaluacion_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resultado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id", nullable = false)
    private Evaluacion evaluacion;

    @Column(name = "puntaje_obtenido")
    @Builder.Default
    private Double puntajeObtenido = 0.0;

    @Column(name = "puntaje_maximo")
    private Integer puntajeMaximo;

    @Column
    @Builder.Default
    private Double porcentaje = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EstadoEvaluacion estado = EstadoEvaluacion.EN_PROGRESO;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Column
    @Builder.Default
    private Integer intentos = 0;

    @Column(name = "tiempo_total_segundos")
    @Builder.Default
    private Integer tiempoTotalSegundos = 0;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}