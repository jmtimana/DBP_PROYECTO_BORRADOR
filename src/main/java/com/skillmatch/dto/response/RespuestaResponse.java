package com.skillmatch.dto.response;

import com.skillmatch.model.enums.EstadoRespuesta;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RespuestaResponse {
    private Long id;
    private Long preguntaId;
    private Long evaluacionId;
    private String lenguaje;
    private String salidaObtenida;
    private Boolean esCorrecta;
    private Long tiempoEjecucionMs;
    private Long memoriaKb;
    private Integer intentos;
    private EstadoRespuesta estado;
    private LocalDateTime createdAt;
}