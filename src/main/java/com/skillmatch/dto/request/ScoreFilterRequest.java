package com.skillmatch.dto.request;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ScoreFilterRequest {
    private Double minScore;
    private Double maxScore;
    private String habilidad;
    private String tipo;
}