package org.pbo.pethealthrecord.app.configs;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomErrorControllerTest {

    private CustomErrorController controller;

    @Mock
    private HttpServletRequest request;

    @Mock
    private Model model;

    @BeforeEach
    void setUp() {
        // Inisialisasi controller secara manual karena tidak ada @Controller
        controller = new CustomErrorController();
    }

    // 1. Test jika Status Code NULL (Masuk ke block else paling luar)
    @Test
    void handleError_WhenStatusIsNull() {
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn(null);

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        verify(model).addAttribute("errorCode", "Unknown");
        verify(model).addAttribute("errorMessage", "Tidak ada status error yang terdeteksi.");
    }

    // 2. Test Error 404 (Not Found)
    @Test
    void handleError_WhenStatusIs404() {
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn(404);

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        verify(model).addAttribute("errorCode", 404);
        verify(model).addAttribute("errorMessage", "Halaman yang kamu cari tidak ditemukan.");
    }

    // 3. Test Error 500 (Internal Server Error)
    @Test
    void handleError_WhenStatusIs500() {
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn(500);

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        verify(model).addAttribute("errorCode", 500);
        verify(model).addAttribute("errorMessage", "Terjadi kesalahan pada server internal.");
    }

    // 4. Test Error 403 (Forbidden)
    @Test
    void handleError_WhenStatusIs403() {
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn(403);

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        verify(model).addAttribute("errorCode", 403);
        verify(model).addAttribute("errorMessage", "Akses ditolak! Kamu harus login.");
    }

    // 5. Test Error Lainnya (Misal 400 - Bad Request)
    @Test
    void handleError_WhenStatusIsOther() {
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn(400);

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        verify(model).addAttribute("errorCode", 400);
        verify(model).addAttribute("errorMessage", "Terjadi kesalahan tidak diketahui.");
    }

    // 6. Test Exception (NumberFormatException) -> Masuk ke catch block
    @Test
    void handleError_WhenStatusIsNotNumber() {
        // Simulasi status code berupa String acak yang bukan angka
        when(request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE)).thenReturn("BukanAngka");

        String viewName = controller.handleError(request, model);

        assertEquals("error", viewName);
        // Pastikan masuk ke block catch
        verify(model).addAttribute("errorCode", "Unknown");
        verify(model).addAttribute("errorMessage", "Terjadi kesalahan format.");
    }
}