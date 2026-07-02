package com.contiq.document.dto;

import lombok.Data;
import java.time.LocalDateTime;

public class DocumentDto {

    @Data
    public static class Response {
        private Long id;
        private String name;
        private Long size;
        private String type;
        private String status;
        private Long projectId;
        private Long uploadedBy;
        private LocalDateTime createdAt;
    }
}
