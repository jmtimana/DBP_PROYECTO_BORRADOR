package com.skillmatch.dto.response;

import com.skillmatch.model.enums.EstadoOferta;
import com.skillmatch.model.enums.Modalidad;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OfertaLaboralDetailResponse {
    private Long id;
    private Long empresaUserId;
    private String empresaNombre;
    private String empresaRazonSocial;
    private String titulo;
    private String descripcion;
    private String ubicacion;
    private Modalidad modalidad;
    private BigDecimal salarioMin;
    private BigDecimal salarioMax;
    private Double scoreMinimo;
    private EstadoOferta estado;
    private Set<HabilidadResponse> habilidades;
    private long totalPostulaciones;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}