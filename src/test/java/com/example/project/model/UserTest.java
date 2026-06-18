package com.example.project.model;

import com.example.project.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.Period;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
    }

    @Test
    void testGetAge_NullDob_ReturnsNull() {
        user.setDob(null);
        assertEquals(null, user.getAge());
    }

    @Test
    void testGetAge_DobInPast_ReturnsAge() {
        user.setDob(LocalDate.of(1990, 1, 1));
        assertEquals(33, user.getAge());
    }

    @Test
    void testGetAge_DobInFuture_ReturnsAge() {
        user.setDob(LocalDate.of(2030, 1, 1));
        assertEquals(0, user.getAge());
    }

    @Test
    void testGetAge_NullDob_ThrowsNullPointerException() {
        when(userService.getAge(any(User.class))).thenThrow(NullPointerException.class);
        assertThrows(NullPointerException.class, () -> user.getAge());
    }

    @Test
    void testGetAge_DobInPast_WithUserService_ReturnsAge() {
        User user = new User();
        user.setDob(LocalDate.of(1990, 1, 1));
        when(userService.getAge(any(User.class))).thenReturn(33);
        assertEquals(33, user.getAge());
    }
}