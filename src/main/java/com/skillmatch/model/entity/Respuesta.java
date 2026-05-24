package com.skillmatch.model.entity;

import com.skillmatch.model.enums.EstadoRespuesta;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "respuestas", indexes = {
        @Index(name = "idx_respuestas_user_evaluacion", columnList = "user_id,evaluacion_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pregunta_id", nullable = false)
    private Pregunta pregunta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id", nullable = false)
    private Evaluacion evaluacion;

    @Column(name = "codigo_enviado", columnDefinition = "TEXT")
    private String codigoEnviado;

    @Column(length = 50)
    private String lenguaje;

    @Column(name = "salida_obtenida", columnDefinition = "TEXT")
    private String salidaObtenida;

    @Column(name = "es_correcta")
    @Builder.Default
    private Boolean esCorrecta = false;

    @Column(name = "tiempo_ejecucion_ms")
    private Long tiempoEjecucionMs;

    @Column(name = "memoria_kb")
    private Long memoriaKb;

    @Column
    @Builder.Default
    private Integer intentos = 1;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private EstadoRespuesta estado = EstadoRespuesta.PENDIENTE;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}