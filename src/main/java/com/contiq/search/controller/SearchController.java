package com.contiq.search.controller;

import com.contiq.search.dto.SearchDto;
import com.contiq.search.service.SearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Search", description = "Full-text search using Elasticsearch")
@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @Operation(summary = "Search documents by keyword")
    @GetMapping
    public SearchDto.PagedResponse search(@RequestParam String query,
                                          @RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        return searchService.search(query, page, size);
    }
}
