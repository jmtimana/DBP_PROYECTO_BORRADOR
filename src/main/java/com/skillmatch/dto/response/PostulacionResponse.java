package com.skillmatch.dto.response;

import com.skillmatch.model.enums.EstadoPostulacion;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PostulacionResponse {
    private Long id;
    private Long userId;
    private String userNombre;
    private Double userSkillMatchScore;
    private Long ofertaLaboralId;
    private String ofertaTitulo;
    private EstadoPostulacion estado;
    private String cartaPresentacion;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}