package com.skillmatch.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class GithubConnectRequest {
    @NotBlank(message = "GitHub token is required")
    private String githubToken;
}