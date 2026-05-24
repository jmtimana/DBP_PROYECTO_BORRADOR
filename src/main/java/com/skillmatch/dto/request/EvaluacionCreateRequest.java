package com.skillmatch.dto.request;

import com.skillmatch.model.enums.Dificultad;
import com.skillmatch.model.enums.TipoPregunta;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EvaluacionCreateRequest {
    @NotBlank @Size(max = 200)
    private String titulo;

    private String descripcion;

    @NotNull
    private TipoPregunta tipo;

    @NotNull
    private Dificultad dificultad;

    @NotNull @Min(60) @Max(7200)
    private Integer tiempoLimiteSegundos;

    @NotNull @Min(1)
    private Integer puntajeMaximo;

    private Set<Long> habilidadIds;
}