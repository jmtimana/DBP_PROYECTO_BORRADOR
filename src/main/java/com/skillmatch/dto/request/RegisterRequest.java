package com.skillmatch.dto.request;

import com.skillmatch.model.enums.TipoUsuario;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d).+$",
            message = "Password must contain at least 1 uppercase letter and 1 number"
    )
    private String password;

    @NotBlank(message = "First name is required")
    @Size(max = 100)
    private String nombre;

    @NotBlank(message = "Last name is required")
    @Size(max = 100)
    private String apellido;

    @NotNull(message = "User type is required")
    private TipoUsuario tipo;

    // Empresa-only fields — validated in service when tipo == EMPRESA
    private String ruc;
    private String razonSocial;
    private String sector;
    private String tamano;
}