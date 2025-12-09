// Lokasi: src/main/java/org.pbo.pethealthrecord.app.dto/AuthResponse.java
package org.pbo.pethealthrecord.app.dto;

public class AuthResponse {
    private String userId; // Diubah ke String (dari UUID) agar konsisten dengan Controller
    private String token;
    private String message; // Ditambahkan: Field pesan yang digunakan Controller
    
    // Constructor final yang dipanggil Controller (String userId, String token, String message)
    public AuthResponse(String userId, String token, String message) {
        this.userId = userId;
        this.token = token;
        this.message = message;
    }
    
    public AuthResponse() {} 

    // --- Getters & Setters ---
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}