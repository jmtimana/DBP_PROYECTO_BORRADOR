package com.skillmatch.dto.request;

import com.skillmatch.model.enums.EstadoPostulacion;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PostulacionEstadoRequest {
    @NotNull(message = "Status is required")
    private EstadoPostulacion estado;
}