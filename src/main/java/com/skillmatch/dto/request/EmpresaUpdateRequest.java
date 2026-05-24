package com.skillmatch.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmpresaUpdateRequest {
    @Size(max = 200)
    private String razonSocial;

    @Size(max = 100)
    private String sector;

    @Size(max = 50)
    private String tamano;

    private String descripcion;

    @Size(max = 200)
    private String web;
}