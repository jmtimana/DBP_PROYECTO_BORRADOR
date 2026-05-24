package com.skillmatch.dto.request;

import com.skillmatch.model.enums.Modalidad;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OfertaLaboralCreateRequest {
    @NotBlank @Size(max = 200)
    private String titulo;

    @NotBlank
    private String descripcion;

    private String ubicacion;

    @NotNull
    private Modalidad modalidad;

    @DecimalMin("0.0")
    private BigDecimal salarioMin;

    @DecimalMin("0.0")
    private BigDecimal salarioMax;

    @DecimalMin("0.0") @DecimalMax("100.0")
    private Double scoreMinimo;

    private Set<Long> habilidadIds;
}