package org.pbo.pethealthrecord.app.dto;

public class LoginForm {
    private String email; // GANTI username MENJADI email
    private String password;

    public LoginForm() {}

    public LoginForm(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // --- GETTER & SETTER ---
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}