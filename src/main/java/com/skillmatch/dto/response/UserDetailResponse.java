package com.skillmatch.dto.response;

import com.skillmatch.model.enums.TipoUsuario;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserDetailResponse {
    private Long id;
    private String email;
    private String nombre;
    private String apellido;
    private TipoUsuario tipo;
    private Double skillMatchScore;
    private Double githubScore;
    private String githubUsername;
    private boolean githubConnected;
    private LocalDateTime githubConnectedAt;
    private Set<HabilidadResponse> habilidades;
    private List<String> roles;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}