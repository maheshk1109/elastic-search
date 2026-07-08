package com.contiq.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class ConfigTest {

    @Test
    void swaggerConfig_openAPI_returnsValidConfig() {
        SwaggerConfig config = new SwaggerConfig();
        OpenAPI openAPI = config.openAPI();
        assertNotNull(openAPI);
        assertNotNull(openAPI.getComponents().getSecuritySchemes());
        assertTrue(openAPI.getComponents().getSecuritySchemes().containsKey("Bearer"));
    }

    @Test
    void securityConfig_passwordEncoder_returnsBCrypt() {
        SecurityConfig config = new SecurityConfig(mock(JwtAuthFilter.class));
        assertTrue(config.passwordEncoder() instanceof BCryptPasswordEncoder);
    }

    @Test
    void securityConfig_instantiation() {
        SecurityConfig config = new SecurityConfig(mock(JwtAuthFilter.class));
        assertNotNull(config);
        assertNotNull(config.passwordEncoder());
    }
}
