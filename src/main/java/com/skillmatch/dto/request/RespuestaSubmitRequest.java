package com.skillmatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RespuestaSubmitRequest {
    @NotNull(message = "Question ID is required")
    private Long preguntaId;

    @NotNull(message = "Evaluation ID is required")
    private Long evaluacionId;

    @NotBlank(message = "Code is required")
    private String codigoEnviado;

    @NotBlank(message = "Language is required")
    private String lenguaje;
}