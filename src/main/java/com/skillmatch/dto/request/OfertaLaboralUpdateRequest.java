package com.skillmatch.dto.request;

import com.skillmatch.model.enums.EstadoOferta;
import com.skillmatch.model.enums.Modalidad;
import lombok.*;
import java.math.BigDecimal;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OfertaLaboralUpdateRequest {
    private String titulo;
    private String descripcion;
    private String ubicacion;
    private Modalidad modalidad;
    private BigDecimal salarioMin;
    private BigDecimal salarioMax;
    private Double scoreMinimo;
    private EstadoOferta estado;
    private Set<Long> habilidadIds;
}