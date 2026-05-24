package com.skillmatch.dto.response;

import com.skillmatch.model.enums.TipoUsuario;
import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AuthResponse {
    private Long userId;
    private String email;
    private String nombre;
    private TipoUsuario tipo;
    private List<String> roles;
    private String accessToken;
    private String refreshToken;
    private String tokenType;

    public static AuthResponseBuilder withDefaults() {
        return AuthResponse.builder().tokenType("Bearer");
    }
}