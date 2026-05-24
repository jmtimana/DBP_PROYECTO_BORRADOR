package com.skillmatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentIntentRequest {
    @NotBlank(message = "Plan is required")
    private String plan; // "PRO" | "ENTERPRISE"
}