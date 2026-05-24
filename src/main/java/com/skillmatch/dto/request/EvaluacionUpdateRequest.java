package com.skillmatch.dto.request;

import com.skillmatch.model.enums.Dificultad;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EvaluacionUpdateRequest {
    @Size(max = 200)
    private String titulo;

    private String descripcion;

    private Dificultad dificultad;

    @Min(60) @Max(7200)
    private Integer tiempoLimiteSegundos;

    private Boolean activa;

    private Set<Long> habilidadIds;
}