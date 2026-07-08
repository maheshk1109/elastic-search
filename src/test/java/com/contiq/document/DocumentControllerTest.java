package com.contiq.document;

import com.contiq.document.controller.DocumentController;
import com.contiq.document.dto.DocumentDto;
import com.contiq.document.service.DocumentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentControllerTest {

    @Mock DocumentService documentService;
    @InjectMocks DocumentController documentController;

    @Test
    void uploadDocument_success() throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "content".getBytes());
        DocumentDto.Response response = new DocumentDto.Response();
        response.setId(1L);
        response.setName("test.txt");

        when(documentService.uploadDocument(file, 1L)).thenReturn(response);

        DocumentDto.Response result = documentController.uploadDocument(file, 1L);
        assertEquals("test.txt", result.getName());
    }

    @Test
    void getAllDocuments_success() {
        DocumentDto.Response response = new DocumentDto.Response();
        response.setId(1L);
        when(documentService.getAllDocuments()).thenReturn(List.of(response));

        List<DocumentDto.Response> result = documentController.getAllDocuments();
        assertEquals(1, result.size());
    }

    @Test
    void getDocument_success() {
        DocumentDto.Response response = new DocumentDto.Response();
        response.setId(1L);
        when(documentService.getDocument(1L)).thenReturn(response);

        DocumentDto.Response result = documentController.getDocument(1L);
        assertEquals(1L, result.getId());
    }

    @Test
    void getDocumentsByUser_success() {
        when(documentService.getDocumentsByUser(1L)).thenReturn(List.of());
        List<DocumentDto.Response> result = documentController.getDocumentsByUser(1L);
        assertNotNull(result);
    }

    @Test
    void deleteDocument_success() {
        documentController.deleteDocument(1L);
        verify(documentService).deleteDocument(1L);
    }
}
