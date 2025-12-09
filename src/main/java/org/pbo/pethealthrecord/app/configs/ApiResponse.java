package org.pbo.pethealthrecord.app.configs;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    
    private int status; 
    private String message;
    private T data;

    // 1. Constructor Kosong (Wajib untuk Deserialisasi Jackson)
    public ApiResponse() {}

    // 2. Constructor Utama
    public ApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    // --- Static Factory Methods ---
    
    // Metode untuk Respons Sukses (tanpa data)
    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(HttpStatus.OK.value(), "Success", null);
    }

    // Metode untuk Respons Sukses (dengan data)
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(HttpStatus.OK.value(), "Success", data);
    }
    
    // Metode untuk Respons Gagal (klien/server error)
    public static <T> ApiResponse<T> error(HttpStatus httpStatus, String message) {
        return new ApiResponse<>(httpStatus.value(), message, null);
    }
    
    // --- Getters and Setters (Dipertahankan) ---
    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public void setStatus(int status) { this.status = status; }
    public void setMessage(String message) { this.message = message; }
    public void setData(T data) { this.data = data; }
}