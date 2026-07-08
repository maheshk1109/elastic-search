package com.contiq.search;

import com.contiq.document.model.Document;
import com.contiq.search.dto.SearchDto;
import com.contiq.search.model.DocumentIndex;
import com.contiq.search.mapper.DocumentIndexMapper;
import com.contiq.search.repository.DocumentSearchRepository;
import com.contiq.search.service.SearchService;
import com.contiq.user.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock DocumentSearchRepository documentSearchRepository;
    @Mock ElasticsearchOperations elasticsearchOperations;
    @Mock DocumentIndexMapper documentIndexMapper;
    @InjectMocks SearchService searchService;

    private Document document;
    private DocumentIndex documentIndex;

    @BeforeEach
    void setUp() {
        User user = new User();
        user.setId(1L);

        document = new Document();
        document.setId(1L);
        document.setName("test.txt");
        document.setType("text/plain");
        document.setUploadedBy(user);

        documentIndex = new DocumentIndex();
        documentIndex.setId("1");
        documentIndex.setDocumentId(1L);
        documentIndex.setDocumentName("test.txt");
        documentIndex.setFileType("text/plain");
        documentIndex.setContent("cloud computing AWS services");
    }

    @Test
    void indexDocument_success() {
        when(documentIndexMapper.toIndex(any(), any())).thenReturn(documentIndex);
        searchService.indexDocument(document, "cloud computing");
        verify(documentSearchRepository).save(any(DocumentIndex.class));
    }

    @Test
    void deleteDocument_success() {
        searchService.deleteDocument(1L);
        verify(documentSearchRepository).deleteByDocumentId(1L);
    }

    @Test
    @SuppressWarnings("unchecked")
    void search_success() {
        SearchHit<DocumentIndex> hit = mock(SearchHit.class);
        SearchHits<DocumentIndex> hits = mock(SearchHits.class);

        when(hit.getContent()).thenReturn(documentIndex);
        when(hits.getSearchHits()).thenReturn(List.of(hit));
        when(hits.getTotalHits()).thenReturn(1L);
        when(elasticsearchOperations.search(any(CriteriaQuery.class), eq(DocumentIndex.class)))
                .thenReturn(hits);

        SearchDto.PagedResponse response = searchService.search("cloud", 0, 10);

        assertEquals(1, response.getTotalElements());
        assertEquals(1, response.getContent().size());
        assertEquals("test.txt", response.getContent().get(0).getDocumentName());
    }

    @Test
    @SuppressWarnings("unchecked")
    void search_longContent_truncated() {
        documentIndex.setContent("a".repeat(300));

        SearchHit<DocumentIndex> hit = mock(SearchHit.class);
        SearchHits<DocumentIndex> hits = mock(SearchHits.class);

        when(hit.getContent()).thenReturn(documentIndex);
        when(hits.getSearchHits()).thenReturn(List.of(hit));
        when(hits.getTotalHits()).thenReturn(1L);
        when(elasticsearchOperations.search(any(CriteriaQuery.class), eq(DocumentIndex.class)))
                .thenReturn(hits);

        SearchDto.PagedResponse response = searchService.search("a", 0, 10);

        assertTrue(response.getContent().get(0).getHighlight().endsWith("..."));
    }
}
