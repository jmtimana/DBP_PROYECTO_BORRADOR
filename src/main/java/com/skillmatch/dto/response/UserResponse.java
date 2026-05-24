package com.skillmatch.dto.response;

import com.skillmatch.model.enums.TipoUsuario;
import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserResponse {
    private Long id;
    private String email;
    private String nombre;
    private String apellido;
    private TipoUsuario tipo;
    private Double skillMatchScore;
    private Double githubScore;
    private String githubUsername;
    private LocalDateTime createdAt;
}