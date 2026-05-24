package com.skillmatch.model.entity;

import com.skillmatch.model.enums.TipoPregunta;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "preguntas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id", nullable = false)
    private Evaluacion evaluacion;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String enunciado;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pregunta", nullable = false, length = 20)
    private TipoPregunta tipoPregunta;

    @Column(length = 50)
    private String lenguaje;

    @Column(name = "codigo_plantilla", columnDefinition = "TEXT")
    private String codigoPlantilla;

    @Column(name = "solucion_esperada", columnDefinition = "TEXT")
    private String solucionEsperada;

    @Column(name = "casos_de_prueba", columnDefinition = "TEXT")
    private String casosDePrueba;

    @Column(nullable = false)
    private Integer puntaje;

    @Column(nullable = false)
    @Builder.Default
    private Integer orden = 1;
}