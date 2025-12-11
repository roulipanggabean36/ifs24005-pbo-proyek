package org.pbo.pethealthrecord.app.controllers;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.dto.LoginForm;
import org.pbo.pethealthrecord.app.dto.RegisterForm;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.services.AuthTokenService;
import org.pbo.pethealthrecord.app.services.UserService;
import org.springframework.ui.Model;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @InjectMocks
    private UserController controller;

    @Mock
    private UserService userService;

    @Mock
    private AuthTokenService tokenService; // Sesuaikan nama dengan controller Anda

    @Mock
    private Model model;

    @Mock
    private HttpServletResponse response;

    // --- 1. ROOT REDIRECT (Memperbaiki Error 0% coverage) ---
    @Test
    void rootRedirect() {
        String view = controller.rootRedirect();
        assertEquals("redirect:/login", view);
    }

    // --- 2. LOGIN PAGE ---
    @Test
    void loginPage() {
        String view = controller.loginPage(model);
        // Controller return AuthView.LOGIN (biasanya string "auth-login" atau "login")
        // Sesuaikan dengan return value AuthView.LOGIN Anda. 
        // Berdasarkan error sebelumnya, sepertinya stringnya "login".
        assertEquals("login", view); 
    }

    // --- 3. LOGIN PROCESS ---
    @Test
    void login_Success() {
        // Skenario: Login Berhasil (User != null)
        User user = new User();
        user.setId(UUID.randomUUID());
        LoginForm form = new LoginForm();

        when(userService.login(any(LoginForm.class))).thenReturn(user);
        when(tokenService.createToken(user.getId())).thenReturn("new-token");

        String view = controller.login(form, response);

        verify(response).addCookie(any()); // Pastikan cookie dibuat
        assertEquals("redirect:/pet", view);
    }

    @Test
    void login_Failed_NullUser() {
        // Skenario: Login Gagal (User == null) -> MEMPERBAIKI BRANCH COVERAGE 50%
        LoginForm form = new LoginForm();
        
        // Mock service mengembalikan null (user tidak ditemukan/password salah)
        when(userService.login(any(LoginForm.class))).thenReturn(null);

        String view = controller.login(form, response);

        // Harus redirect ke login error sesuai kode controller
        assertEquals("redirect:/login?error", view);
        
        // Pastikan TIDAK membuat token
        verify(tokenService, never()).createToken(any());
    }

    // --- 4. REGISTER PAGE ---
    @Test
    void registerPage() {
        String view = controller.registerPage(model);
        // Sesuaikan dengan AuthView.REGISTER (biasanya "register" atau "auth-register")
        assertEquals("register", view);
    }

    // --- 5. REGISTER PROCESS ---
    @Test
    void register_Success() {
        RegisterForm form = new RegisterForm();
        
        // Method register void? Sesuaikan mockingnya
        // Jika void: doNothing().when(userService).register(any());
        // Jika return User: when(userService.register(any())).thenReturn(new User());
        
        // Asumsi berdasarkan kode controller Anda: userService.register(form);
        // Kita anggap dia void atau return object tapi tidak dipakai di controller
        // Gunakan lenient() agar aman jika methodnya return value tapi kita tidak mock returnnya
        lenient().when(userService.register(any(RegisterForm.class))).thenReturn(new User());

        String view = controller.register(form);

        assertEquals("redirect:/login", view);
    }

    // --- 6. LOGOUT ---
    @Test
    void logout() {
        String view = controller.logout(response);
        
        verify(response).addCookie(any()); // Cookie dihapus (MaxAge 0)
        assertEquals("redirect:/login", view);
    }
}