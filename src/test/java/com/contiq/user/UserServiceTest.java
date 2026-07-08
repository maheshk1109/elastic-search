package com.contiq.user;

import com.contiq.exception.DuplicateResourceException;
import com.contiq.exception.InvalidCredentialsException;
import com.contiq.exception.ResourceNotFoundException;
import com.contiq.user.dto.UserDto;
import com.contiq.user.model.User;
import com.contiq.user.repository.UserRepository;
import com.contiq.user.service.JwtService;
import com.contiq.user.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository userRepository;
    @Mock PasswordEncoder passwordEncoder;
    @Mock JwtService jwtService;
    @InjectMocks UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john@example.com");
        user.setPassword("encoded");
        user.setAuthProvider("LOCAL");
    }

    @Test
    void register_success() {
        UserDto.RegisterRequest req = new UserDto.RegisterRequest();
        req.setFirstName("John");
        req.setLastName("Doe");
        req.setEmail("john@example.com");
        req.setPassword("password");

        when(userRepository.existsByEmail(req.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(req.getPassword())).thenReturn("encoded");
        when(userRepository.save(any())).thenReturn(user);

        UserDto.Response response = userService.register(req);

        assertEquals("john@example.com", response.getEmail());
        verify(userRepository).save(any());
    }

    @Test
    void register_duplicateEmail_throws() {
        UserDto.RegisterRequest req = new UserDto.RegisterRequest();
        req.setEmail("john@example.com");
        when(userRepository.existsByEmail(req.getEmail())).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> userService.register(req));
    }

    @Test
    void login_success() {
        UserDto.LoginRequest req = new UserDto.LoginRequest();
        req.setEmail("john@example.com");
        req.setPassword("password");

        when(userRepository.findByEmail(req.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(req.getPassword(), user.getPassword())).thenReturn(true);
        when(jwtService.generateToken(user.getEmail())).thenReturn("token");

        UserDto.LoginResponse response = userService.login(req);

        assertEquals("token", response.getToken());
        assertEquals("john@example.com", response.getEmail());
    }

    @Test
    void login_userNotFound_throws() {
        UserDto.LoginRequest req = new UserDto.LoginRequest();
        req.setEmail("unknown@example.com");
        when(userRepository.findByEmail(req.getEmail())).thenReturn(Optional.empty());

        assertThrows(InvalidCredentialsException.class, () -> userService.login(req));
    }

    @Test
    void login_wrongPassword_throws() {
        UserDto.LoginRequest req = new UserDto.LoginRequest();
        req.setEmail("john@example.com");
        req.setPassword("wrong");

        when(userRepository.findByEmail(req.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(req.getPassword(), user.getPassword())).thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> userService.login(req));
    }

    @Test
    void getUser_success() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        UserDto.Response response = userService.getUser(1L);
        assertEquals(1L, response.getId());
    }

    @Test
    void getUser_notFound_throws() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> userService.getUser(99L));
    }
}
