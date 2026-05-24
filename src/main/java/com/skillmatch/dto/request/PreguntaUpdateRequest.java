package com.skillmatch.dto.request;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PreguntaUpdateRequest {
    private String enunciado;
    private String lenguaje;
    private String codigoPlantilla;
    private String solucionEsperada;
    private String casosDePrueba;
    private Integer puntaje;
    private Integer orden;
}