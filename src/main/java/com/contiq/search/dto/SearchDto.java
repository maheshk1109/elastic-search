package com.contiq.search.dto;

import lombok.Data;
import java.util.List;

public class SearchDto {

    private SearchDto() {}

    @Data
    public static class Response {
        private Long documentId;
        private String documentName;
        private String fileType;
        private String highlight;
    }

    @Data
    public static class PagedResponse {
        private List<Response> content;
        private long totalElements;
        private int totalPages;
        private int page;
        private int size;
    }
}
