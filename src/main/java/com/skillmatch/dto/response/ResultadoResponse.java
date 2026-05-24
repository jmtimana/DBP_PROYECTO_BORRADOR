package com.skillmatch.dto.response;

import com.skillmatch.model.enums.EstadoEvaluacion;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ResultadoResponse {
    private Long id;
    private Long userId;
    private Long evaluacionId;
    private String evaluacionTitulo;
    private Double puntajeObtenido;
    private Integer puntajeMaximo;
    private Double porcentaje;
    private EstadoEvaluacion estado;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Integer intentos;
    private Integer tiempoTotalSegundos;
    private LocalDateTime createdAt;
}