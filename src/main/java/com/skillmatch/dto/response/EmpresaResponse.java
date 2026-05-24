package com.skillmatch.dto.response;

import com.skillmatch.model.enums.Suscripcion;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmpresaResponse {
    private Long id;
    private Long userId;
    private String email;
    private String nombre;
    private String ruc;
    private String razonSocial;
    private String sector;
    private String tamano;
    private String descripcion;
    private String web;
    private Suscripcion suscripcion;
    private LocalDateTime createdAt;
}