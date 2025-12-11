package org.pbo.pethealthrecord.app.controllers;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.pbo.pethealthrecord.app.dto.LoginForm;
import org.pbo.pethealthrecord.app.dto.RegisterForm;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.services.AuthTokenService;
import org.pbo.pethealthrecord.app.services.UserService;
import org.pbo.pethealthrecord.app.utils.ConstUtil;
import org.pbo.pethealthrecord.app.views.AuthView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired private UserService userService;
    @Autowired private AuthTokenService tokenService;

    // --- TAMBAHKAN BAGIAN INI ---
    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/login"; // Otomatis pindah ke halaman login
    }
    // ----------------------------

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return AuthView.LOGIN;
    }

    // ... (sisanya biarkan sama) ...
    @PostMapping("/login")
    public String login(@ModelAttribute LoginForm form, HttpServletResponse response) {
        User user = userService.login(form);
        if (user != null) {
            String token = tokenService.createToken(user.getId());
            Cookie cookie = new Cookie(ConstUtil.AUTH_COOKIE_NAME, token);
            cookie.setPath("/");
            cookie.setMaxAge(86400);
            response.addCookie(cookie);
            return "redirect:/pet";
        }
        return "redirect:/login?error";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return AuthView.REGISTER;
    }

    @PostMapping("/register")
    public String register(@ModelAttribute RegisterForm form) {
        userService.register(form);
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        Cookie cookie = new Cookie(ConstUtil.AUTH_COOKIE_NAME, null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/login";
    }
}