package com.skillmatch.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class HabilidadCreateRequest {
    @NotBlank @Size(max = 100)
    private String nombre;

    @Size(max = 100)
    private String categoria;

    private String descripcion;
}