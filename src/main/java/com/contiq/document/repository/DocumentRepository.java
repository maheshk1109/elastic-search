package com.contiq.document.repository;

import com.contiq.document.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByUploadedById(Long userId);
    List<Document> findByType(String type);
}
