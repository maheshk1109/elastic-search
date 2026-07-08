package com.contiq.document;

import com.contiq.document.dto.DocumentDto;
import com.contiq.document.model.Document;
import com.contiq.document.mapper.DocumentMapper;
import com.contiq.document.repository.DocumentRepository;
import com.contiq.document.service.DocumentService;
import com.contiq.exception.ResourceNotFoundException;
import com.contiq.search.service.SearchService;
import com.contiq.user.model.User;
import com.contiq.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentServiceTest {

    @Mock DocumentRepository documentRepository;
    @Mock UserRepository userRepository;
    @Mock SearchService searchService;
    @Mock DocumentMapper documentMapper;
    @InjectMocks DocumentService documentService;

    private User user;
    private Document document;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(documentService, "uploadDir", "target/test-uploads/");

        user = new User();
        user.setId(1L);
        user.setEmail("john@example.com");

        document = new Document();
        document.setId(1L);
        document.setName("test.txt");
        document.setSize(100L);
        document.setType("text/plain");
        document.setStatus("INDEXED");
        document.setUploadedBy(user);
    }

    @Test
    void uploadDocument_success() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file", "test.txt", "text/plain",
                "cloud computing AWS".getBytes());

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(documentRepository.save(any())).thenReturn(document);
        when(documentMapper.toResponse(any())).thenReturn(new DocumentDto.Response() {{ setName("test.txt"); }});

        DocumentDto.Response response = documentService.uploadDocument(file, 1L);

        assertEquals("test.txt", response.getName());
        verify(searchService).indexDocument(any(), any());
    }

    @Test
    void uploadDocument_userNotFound_throws() {
        MockMultipartFile file = new MockMultipartFile(
                "file", "test.txt", "text/plain", "content".getBytes());

        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> documentService.uploadDocument(file, 99L));
    }

    @Test
    void getAllDocuments_success() {
        when(documentRepository.findAll()).thenReturn(List.of(document));
        when(documentMapper.toResponse(document)).thenReturn(new DocumentDto.Response() {{ setName("test.txt"); setId(1L); }});
        List<DocumentDto.Response> result = documentService.getAllDocuments();
        assertEquals(1, result.size());
        assertEquals("test.txt", result.get(0).getName());
    }

    @Test
    void getDocument_success() {
        when(documentRepository.findById(1L)).thenReturn(Optional.of(document));
        when(documentMapper.toResponse(document)).thenReturn(new DocumentDto.Response() {{ setId(1L); }});
        DocumentDto.Response response = documentService.getDocument(1L);
        assertEquals(1L, response.getId());
    }

    @Test
    void getDocument_notFound_throws() {
        when(documentRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> documentService.getDocument(99L));
    }

    @Test
    void getDocumentsByUser_success() {
        when(documentRepository.findByUploadedById(1L)).thenReturn(List.of(document));
        when(documentMapper.toResponse(document)).thenReturn(new DocumentDto.Response() {{ setId(1L); }});
        List<DocumentDto.Response> result = documentService.getDocumentsByUser(1L);
        assertEquals(1, result.size());
    }

    @Test
    void deleteDocument_success() {
        when(documentRepository.findById(1L)).thenReturn(Optional.of(document));
        documentService.deleteDocument(1L);
        verify(searchService).deleteDocument(1L);
        verify(documentRepository).delete(document);
    }

    @Test
    void deleteDocument_notFound_throws() {
        when(documentRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> documentService.deleteDocument(99L));
    }
}
