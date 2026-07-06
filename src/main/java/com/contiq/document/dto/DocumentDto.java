package com.contiq.document.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

public class DocumentDto {

    private DocumentDto() {}

    @Data
    public static class Request {
        @NotNull(message = "User ID is required")
        private Long userId;
    }

    @Data
    public static class Response {
        private Long id;
        private String name;
        private Long size;
        private String type;
        private String status;
        private Long uploadedBy;
        private LocalDateTime createdAt;
    }
}
