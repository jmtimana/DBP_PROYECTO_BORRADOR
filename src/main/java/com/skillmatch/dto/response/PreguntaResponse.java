package com.skillmatch.dto.response;

import com.skillmatch.model.enums.TipoPregunta;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PreguntaResponse {
    private Long id;
    private Long evaluacionId;
    private String enunciado;
    private TipoPregunta tipoPregunta;
    private String lenguaje;
    private String codigoPlantilla;
    private String casosDePrueba;
    private Integer puntaje;
    private Integer orden;
    // solucionEsperada NOT exposed — only compared server-side
}