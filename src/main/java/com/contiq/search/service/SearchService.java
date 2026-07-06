package com.contiq.search.service;

import com.contiq.document.model.Document;
import com.contiq.search.dto.SearchDto;
import com.contiq.search.model.DocumentIndex;
import com.contiq.search.repository.DocumentSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final DocumentSearchRepository documentSearchRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    public void indexDocument(Document document, String content) {
        DocumentIndex index = new DocumentIndex();
        index.setId(document.getId().toString());
        index.setDocumentId(document.getId());
        index.setUploadedBy(document.getUploadedBy() != null ? document.getUploadedBy().getId() : null);
        index.setDocumentName(document.getName());
        index.setContent(content);
        index.setFileType(document.getType());
        index.setCreatedAt(LocalDateTime.now(ZoneOffset.UTC).toString());
        documentSearchRepository.save(index);
    }

    public void deleteDocument(Long documentId) {
        documentSearchRepository.deleteByDocumentId(documentId);
    }

    public SearchDto.PagedResponse search(String query, int page, int size) {
        Criteria criteria = new Criteria("content").contains(query);
        CriteriaQuery criteriaQuery = new CriteriaQuery(criteria);
        SearchHits<DocumentIndex> hits = elasticsearchOperations.search(criteriaQuery, DocumentIndex.class);

        List<SearchDto.Response> results = hits.getSearchHits().stream()
                .map(hit -> {
                    SearchDto.Response r = new SearchDto.Response();
                    r.setDocumentId(hit.getContent().getDocumentId());
                    r.setDocumentName(hit.getContent().getDocumentName());
                    r.setFileType(hit.getContent().getFileType());
                    r.setHighlight(hit.getContent().getContent().length() > 200
                            ? hit.getContent().getContent().substring(0, 200) + "..."
                            : hit.getContent().getContent());
                    return r;
                }).toList();

        SearchDto.PagedResponse response = new SearchDto.PagedResponse();
        response.setContent(results);
        response.setTotalElements(hits.getTotalHits());
        response.setTotalPages((int) Math.ceil((double) hits.getTotalHits() / size));
        response.setPage(page);
        response.setSize(size);
        return response;
    }
}
