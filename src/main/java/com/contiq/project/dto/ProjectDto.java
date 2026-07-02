package com.contiq.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

public class ProjectDto {

    @Data
    public static class Request {
        @NotBlank(message = "Project name is required")
        private String name;

        @NotNull(message = "Organisation ID is required")
        private Long organisationId;
    }

    @Data
    public static class Response {
        private Long id;
        private String name;
        private Long organisationId;
        private Long createdBy;
        private LocalDateTime createdAt;
    }
}
