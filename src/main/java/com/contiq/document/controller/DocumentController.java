package com.contiq.document.controller;

import com.contiq.document.dto.DocumentDto;
import com.contiq.document.service.DocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Tag(name = "Documents", description = "Document upload and management APIs")
@RestController
@RequestMapping("/api/v1/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @Operation(summary = "Upload a document")
    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentDto.Response uploadDocument(@RequestPart("file") MultipartFile file,
                                               @RequestParam Long userId) throws IOException, org.apache.tika.exception.TikaException {
        return documentService.uploadDocument(file, userId);
    }

    @Operation(summary = "Get all documents")
    @GetMapping
    public List<DocumentDto.Response> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @Operation(summary = "Get document by ID")
    @GetMapping("/{id}")
    public DocumentDto.Response getDocument(@PathVariable Long id) {
        return documentService.getDocument(id);
    }

    @Operation(summary = "Get documents uploaded by user")
    @GetMapping("/user/{userId}")
    public List<DocumentDto.Response> getDocumentsByUser(@PathVariable Long userId) {
        return documentService.getDocumentsByUser(userId);
    }

    @Operation(summary = "Delete a document")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
    }
}
