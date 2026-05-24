package com.skillmatch.dto.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class HabilidadResponse {
    private Long id;
    private String nombre;
    private String categoria;
    private String descripcion;
}