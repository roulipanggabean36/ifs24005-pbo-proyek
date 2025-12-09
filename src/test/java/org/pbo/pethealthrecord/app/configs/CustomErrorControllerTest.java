package org.pbo.pethealthrecord.app.configs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;

class CustomErrorControllerTest {

    @Test
    @DisplayName("Mengembalikan response error 500 jika status code null")
    void testHandleErrorReturns500Default() {
        // ARRANGE
        // Kita instansiasi controller biasa (tanpa argument, karena constructor ErrorAttributes sudah dihapus)
        CustomErrorController controller = new CustomErrorController();

        // Mock HttpServletRequest
        HttpServletRequest request = mock(HttpServletRequest.class);

        // Simulasi: Tidak ada status code (null), kode harusnya menganggap ini 500
        when(request.getAttribute("jakarta.servlet.error.status_code")).thenReturn(null);

        // ACT
        ResponseEntity<Map<String, Object>> result = controller.handleError(request);

        // ASSERT
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, result.getStatusCode());
        assertEquals(500, result.getBody().get("status"));
        assertEquals("Internal Server Error", result.getBody().get("error"));
    }

    @Test
    @DisplayName("Mengembalikan response error 404 sesuai atribut request")
    void testHandleErrorReturns404() {
        // ARRANGE
        CustomErrorController controller = new CustomErrorController();
        HttpServletRequest request = mock(HttpServletRequest.class);

        // Simulasi: Request membawa status code 404
        when(request.getAttribute("jakarta.servlet.error.status_code")).thenReturn(404);
        when(request.getAttribute("jakarta.servlet.error.request_uri")).thenReturn("/api/salah-alamat");

        // ACT
        ResponseEntity<Map<String, Object>> result = controller.handleError(request);

        // ASSERT
        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals(404, result.getBody().get("status"));
        assertEquals("Not Found", result.getBody().get("error"));
        assertEquals("/api/salah-alamat", result.getBody().get("path"));
    }
}