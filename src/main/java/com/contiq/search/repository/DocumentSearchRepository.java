package com.contiq.search.repository;

import com.contiq.search.model.DocumentIndex;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import java.util.List;

public interface DocumentSearchRepository extends ElasticsearchRepository<DocumentIndex, String> {
    List<DocumentIndex> findByProjectId(Long projectId);
    void deleteByDocumentId(Long documentId);
}
