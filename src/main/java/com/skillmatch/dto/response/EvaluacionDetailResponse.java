package com.skillmatch.dto.response;

import com.skillmatch.model.enums.Dificultad;
import com.skillmatch.model.enums.TipoPregunta;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EvaluacionDetailResponse {
    private Long id;
    private String titulo;
    private String descripcion;
    private TipoPregunta tipo;
    private Dificultad dificultad;
    private Integer tiempoLimiteSegundos;
    private Integer puntajeMaximo;
    private Boolean activa;
    private Set<HabilidadResponse> habilidades;
    private List<PreguntaResponse> preguntas;
    private LocalDateTime createdAt;
}