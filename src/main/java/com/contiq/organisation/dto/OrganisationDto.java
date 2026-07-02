package com.contiq.organisation.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;

public class OrganisationDto {

    @Data
    public static class Request {
        @NotBlank(message = "Organisation name is required")
        private String name;
    }

    @Data
    public static class Response {
        private Long id;
        private String name;
        private LocalDateTime createdAt;
    }
}
