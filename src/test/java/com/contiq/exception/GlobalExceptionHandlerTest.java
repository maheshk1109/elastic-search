package com.contiq.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleNotFound_returns404() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleNotFound(new ResourceNotFoundException("not found"));
        assertEquals(404, response.getStatusCode().value());
        assertEquals("NOT_FOUND", response.getBody().getError());
    }

    @Test
    void handleDuplicate_returns409() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleDuplicate(new DuplicateResourceException("duplicate"));
        assertEquals(409, response.getStatusCode().value());
        assertEquals("CONFLICT", response.getBody().getError());
    }

    @Test
    void handleInvalidCredentials_returns401() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleInvalidCredentials(new InvalidCredentialsException("invalid"));
        assertEquals(401, response.getStatusCode().value());
        assertEquals("UNAUTHORIZED", response.getBody().getError());
    }

    @Test
    void handleValidation_returns400() {
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = new FieldError("obj", "email", "must not be blank");
        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError));

        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleValidation(ex);
        assertEquals(400, response.getStatusCode().value());
        assertEquals("VALIDATION_FAILED", response.getBody().getError());
    }

    @Test
    void handleMaxUploadSize_returns413() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleMaxUploadSize(new MaxUploadSizeExceededException(10));
        assertEquals(413, response.getStatusCode().value());
        assertEquals("FILE_TOO_LARGE", response.getBody().getError());
    }

    @Test
    void handleGeneral_returns500() {
        ResponseEntity<GlobalExceptionHandler.ErrorResponse> response =
                handler.handleGeneral(new RuntimeException("error"));
        assertEquals(500, response.getStatusCode().value());
        assertEquals("INTERNAL_SERVER_ERROR", response.getBody().getError());
    }
}
