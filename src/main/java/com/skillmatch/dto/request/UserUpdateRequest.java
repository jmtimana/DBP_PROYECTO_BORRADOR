package com.skillmatch.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserUpdateRequest {
    @Size(max = 100)
    private String nombre;

    @Size(max = 100)
    private String apellido;
}