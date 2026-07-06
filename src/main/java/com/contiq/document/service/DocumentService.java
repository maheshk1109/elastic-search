package com.contiq.document.service;

import com.contiq.document.dto.DocumentDto;
import com.contiq.document.model.Document;
import com.contiq.document.repository.DocumentRepository;
import com.contiq.exception.ResourceNotFoundException;
import com.contiq.search.service.SearchService;
import com.contiq.user.model.User;
import com.contiq.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final SearchService searchService;

    @Value("${file.upload.dir}")
    private String uploadDir;

    public DocumentDto.Response uploadDocument(MultipartFile file, Long userId) throws IOException, org.apache.tika.exception.TikaException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);
        Files.copy(file.getInputStream(), filePath);

        Tika tika = new Tika();
        String content = tika.parseToString(filePath.toFile());

        Document document = new Document();
        document.setName(file.getOriginalFilename());
        document.setFilePath(filePath.toString());
        document.setSize(file.getSize());
        document.setType(file.getContentType());
        document.setStatus("UPLOADED");
        document.setUploadedBy(user);

        Document saved = documentRepository.save(document);
        searchService.indexDocument(saved, content);
        saved.setStatus("INDEXED");
        documentRepository.save(saved);

        return toResponse(saved);
    }

    public List<DocumentDto.Response> getAllDocuments() {
        return documentRepository.findAll()
                .stream().map(this::toResponse).toList();
    }

    public DocumentDto.Response getDocument(Long id) {
        return toResponse(documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found: " + id)));
    }

    public List<DocumentDto.Response> getDocumentsByUser(Long userId) {
        return documentRepository.findByUploadedById(userId)
                .stream().map(this::toResponse).toList();
    }

    public void deleteDocument(Long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document not found: " + id));
        searchService.deleteDocument(id);
        documentRepository.delete(document);
    }

    private DocumentDto.Response toResponse(Document d) {
        DocumentDto.Response r = new DocumentDto.Response();
        r.setId(d.getId());
        r.setName(d.getName());
        r.setSize(d.getSize());
        r.setType(d.getType());
        r.setStatus(d.getStatus());
        r.setUploadedBy(d.getUploadedBy() != null ? d.getUploadedBy().getId() : null);
        r.setCreatedAt(d.getCreatedAt());
        return r;
    }
}
