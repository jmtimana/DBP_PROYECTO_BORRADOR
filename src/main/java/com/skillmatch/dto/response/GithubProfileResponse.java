package com.skillmatch.dto.response;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class GithubProfileResponse {
    private String githubUsername;
    private String avatarUrl;
    private Integer publicRepos;
    private Integer totalStars;
    private Integer totalForks;
    private List<String> topLanguages;
    private Double githubScore;
    private LocalDateTime connectedAt;
}