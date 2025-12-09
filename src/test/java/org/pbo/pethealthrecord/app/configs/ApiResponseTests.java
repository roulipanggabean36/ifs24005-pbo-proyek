// src/test/java/org/delcom/app/configs/ApiResponseTests.java

package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

// Kelas mock sederhana untuk pengujian data generik
class TestData {
    private String name;
    public TestData(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

public class ApiResponseTests {
    
    @Test
    @DisplayName("Menggunakan konstruktor ApiResponse untuk Sukses (200)")
    void testApiResponseSuccessStructure() {
        // ARRANGE
        TestData data = new TestData("Data Pet");
        
        // ACT
        // Menggunakan status code integer, bukan string "success"
        ApiResponse<TestData> response = new ApiResponse<>(HttpStatus.OK.value(), "Pet berhasil ditambahkan.", data);
        
        // ASSERT
        assertEquals(200, response.getStatus());
        assertEquals("Pet berhasil ditambahkan.", response.getMessage());
        assertEquals("Data Pet", response.getData().getName());
    }
    
    @Test
    @DisplayName("Menggunakan konstruktor ApiResponse untuk Error (401)")
    void testApiResponseErrorStructure() {
        // ACT
        ApiResponse<String> response = new ApiResponse<>(HttpStatus.UNAUTHORIZED.value(), "Token tidak valid.", null);
        
        // ASSERT
        assertEquals(401, response.getStatus());
        assertEquals("Token tidak valid.", response.getMessage());
        assertNull(response.getData());
    }
}