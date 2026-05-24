package com.skillmatch.dto.request;

import com.skillmatch.model.enums.TipoPregunta;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PreguntaCreateRequest {
    @NotBlank
    private String enunciado;

    @NotNull
    private TipoPregunta tipoPregunta;

    private String lenguaje;
    private String codigoPlantilla;

    @NotBlank
    private String solucionEsperada;

    private String casosDePrueba;

    @NotNull @Min(1)
    private Integer puntaje;

    @Min(1)
    private Integer orden;
}