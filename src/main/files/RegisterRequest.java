package com.skillmatch.dto.request;
import com.skillmatch.model.enums.TipoUsuario;
import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class RegisterRequest {
    @NotBlank @Size(max = 100) private String nombre;
    @NotBlank @Size(max = 100) private String apellido;
    @NotBlank @Email private String email;
    @NotBlank @Size(min = 8, max = 100)
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d).+$", message = "Password must have at least one uppercase letter and one digit")
    private String password;
    @NotNull private TipoUsuario tipoUsuario;
}
