package com.skillmatch.dto.response;
import com.skillmatch.model.enums.TipoUsuario;
import lombok.Builder;
import lombok.Data;
@Data @Builder
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long expiresIn;
    private Long userId;
    private String email;
    private String nombre;
    private TipoUsuario tipoUsuario;
}
