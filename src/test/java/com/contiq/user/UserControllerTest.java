package com.contiq.user;

import com.contiq.search.controller.SearchController;
import com.contiq.search.dto.SearchDto;
import com.contiq.search.service.SearchService;
import com.contiq.user.controller.UserController;
import com.contiq.user.dto.UserDto;
import com.contiq.user.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock UserService userService;
    @InjectMocks UserController userController;

    @Test
    void register_success() {
        UserDto.RegisterRequest req = new UserDto.RegisterRequest();
        UserDto.Response response = new UserDto.Response();
        response.setId(1L);
        when(userService.register(req)).thenReturn(response);

        UserDto.Response result = userController.register(req);
        assertEquals(1L, result.getId());
    }

    @Test
    void login_success() {
        UserDto.LoginRequest req = new UserDto.LoginRequest();
        UserDto.LoginResponse response = new UserDto.LoginResponse();
        response.setToken("token");
        when(userService.login(req)).thenReturn(response);

        UserDto.LoginResponse result = userController.login(req);
        assertEquals("token", result.getToken());
    }

    @Test
    void getUser_success() {
        UserDto.Response response = new UserDto.Response();
        response.setId(1L);
        when(userService.getUser(1L)).thenReturn(response);

        UserDto.Response result = userController.getUser(1L);
        assertEquals(1L, result.getId());
    }
}

@ExtendWith(MockitoExtension.class)
class SearchControllerTest {

    @Mock SearchService searchService;
    @InjectMocks SearchController searchController;

    @Test
    void search_success() {
        SearchDto.PagedResponse response = new SearchDto.PagedResponse();
        response.setContent(List.of());
        response.setTotalElements(0L);
        when(searchService.search("cloud", 0, 10)).thenReturn(response);

        SearchDto.PagedResponse result = searchController.search("cloud", 0, 10);
        assertNotNull(result);
        assertEquals(0L, result.getTotalElements());
    }
}
