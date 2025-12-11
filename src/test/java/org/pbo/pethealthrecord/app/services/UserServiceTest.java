package org.pbo.pethealthrecord.app.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.dto.LoginForm;
import org.pbo.pethealthrecord.app.dto.RegisterForm;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock UserRepository repo;
    @InjectMocks UserService service;

    @Test
    void testRegister() {
        RegisterForm form = new RegisterForm();
        form.setName("Andi");
        form.setEmail("andi@test.com");
        form.setPassword("123");

        when(repo.save(any(User.class))).thenAnswer(i -> i.getArguments()[0]);

        User result = service.register(form);
        
        assertEquals("Andi", result.getName());
        verify(repo).save(any(User.class));
    }

    @Test
    void testLoginSuccess() {
        User dbUser = new User();
        dbUser.setEmail("andi@test.com");
        dbUser.setPassword("123");

        when(repo.findByEmail("andi@test.com")).thenReturn(Optional.of(dbUser));

        LoginForm form = new LoginForm();
        form.setEmail("andi@test.com");
        form.setPassword("123");

        User result = service.login(form);
        assertNotNull(result);
    }
}