package com.contiq;

import com.contiq.document.dto.DocumentDto;
import com.contiq.search.dto.SearchDto;
import com.contiq.search.model.DocumentIndex;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ContiqApplicationTest {

    @Test
    void contextLoads() {
        assertNotNull(ContiqApplication.class.getAnnotation(
                org.springframework.boot.autoconfigure.SpringBootApplication.class));
        ContiqApplication app = new ContiqApplication();
        assertNotNull(app);
    }

    @Test
    void documentIndex_settersAndGetters() {
        DocumentIndex index = new DocumentIndex();
        index.setId("1");
        index.setDocumentId(1L);
        index.setUploadedBy(1L);
        index.setDocumentName("test.txt");
        index.setContent("cloud computing");
        index.setFileType("text/plain");
        index.setCreatedAt("2026-07-06T10:00:00");

        assertEquals("1", index.getId());
        assertEquals(1L, index.getDocumentId());
        assertEquals("test.txt", index.getDocumentName());
        assertEquals("cloud computing", index.getContent());
    }

    @Test
    void searchDto_response_settersAndGetters() {
        SearchDto.Response r = new SearchDto.Response();
        r.setDocumentId(1L);
        r.setDocumentName("test.txt");
        r.setFileType("text/plain");
        r.setHighlight("cloud computing");

        assertEquals(1L, r.getDocumentId());
        assertEquals("test.txt", r.getDocumentName());
    }

    @Test
    void searchDto_pagedResponse_settersAndGetters() {
        SearchDto.PagedResponse pr = new SearchDto.PagedResponse();
        pr.setContent(List.of());
        pr.setTotalElements(0L);
        pr.setTotalPages(0);
        pr.setPage(0);
        pr.setSize(10);

        assertEquals(0L, pr.getTotalElements());
        assertEquals(10, pr.getSize());
    }

    @Test
    void documentDto_response_settersAndGetters() {
        DocumentDto.Response r = new DocumentDto.Response();
        r.setId(1L);
        r.setName("test.txt");
        r.setSize(100L);
        r.setType("text/plain");
        r.setStatus("INDEXED");
        r.setUploadedBy(1L);
        r.setCreatedAt(LocalDateTime.of(2026, java.time.Month.JULY, 6, 10, 0, 0));

        assertEquals(1L, r.getId());
        assertEquals("test.txt", r.getName());
        assertEquals("INDEXED", r.getStatus());
    }

    @Test
    void documentIndex_equalsAndHashCode() {
        DocumentIndex i1 = new DocumentIndex();
        i1.setId("1");
        i1.setDocumentId(1L);
        DocumentIndex i2 = new DocumentIndex();
        i2.setId("1");
        i2.setDocumentId(1L);
        assertEquals(i1, i2);
        assertEquals(i1.hashCode(), i2.hashCode());
        assertNotNull(i1.toString());
    }

    @Test
    void searchDto_equalsAndHashCode() {
        SearchDto.Response r1 = new SearchDto.Response();
        r1.setDocumentId(1L);
        SearchDto.Response r2 = new SearchDto.Response();
        r2.setDocumentId(1L);
        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());

        SearchDto.PagedResponse p1 = new SearchDto.PagedResponse();
        p1.setPage(0);
        SearchDto.PagedResponse p2 = new SearchDto.PagedResponse();
        p2.setPage(0);
        assertEquals(p1, p2);
    }

    @Test
    void documentDto_equalsAndHashCode() {
        DocumentDto.Response r1 = new DocumentDto.Response();
        r1.setId(1L);
        r1.setName("test.txt");
        DocumentDto.Response r2 = new DocumentDto.Response();
        r2.setId(1L);
        r2.setName("test.txt");
        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotNull(r1.toString());

        DocumentDto.Request req1 = new DocumentDto.Request();
        req1.setUserId(1L);
        DocumentDto.Request req2 = new DocumentDto.Request();
        req2.setUserId(1L);
        assertEquals(req1, req2);
    }
}
