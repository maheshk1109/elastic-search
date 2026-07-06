package com.contiq.search.repository;

import com.contiq.search.model.DocumentIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface DocumentSearchRepository extends ElasticsearchRepository<DocumentIndex, String> {
    void deleteByDocumentId(Long documentId);
}
