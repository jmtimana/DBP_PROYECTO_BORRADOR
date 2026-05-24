package com.skillmatch.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PostulacionCreateRequest {
    @NotNull(message = "Job offer ID is required")
    private Long ofertaLaboralId;

    private String cartaPresentacion;
}