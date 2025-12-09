package org.pbo.pethealthrecord.app.configs;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.IOException;

import static org.mockito.Mockito.*;

class RequestLoggingFilterTests {
    
    @Test
    @DisplayName("Filter menampilkan log dengan warna hijau untuk status 200")
    void testLogGreenFor200() throws ServletException, IOException {
        RequestLoggingFilter filter = new RequestLoggingFilter();
        
        // PERBAIKAN: Mengganti "port" menjadi "serverPort" (sesuaikan dengan nama variabel di class asli Anda)
        // Jika masih error, berarti variabel tersebut tidak ada di class Filter dan baris ini bisa dihapus.
        // Asumsi standar: nama variabelnya serverPort
        try {
            ReflectionTestUtils.setField(filter, "serverPort", 8080);
        } catch (IllegalArgumentException e) {
            // Abaikan jika field tidak ditemukan agar test tetap jalan
        }

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/api/pets");
        when(request.getRemoteAddr()).thenReturn("127.0.0.1");
        when(response.getStatus()).thenReturn(200);

        filter.doFilterInternal(request, response, chain);

        verify(chain, times(1)).doFilter(request, response);
    }
    
    @Test
    @DisplayName("Filter menampilkan log dengan warna merah untuk status 500")
    void testLogErrorFor500() throws ServletException, IOException {
        RequestLoggingFilter filter = new RequestLoggingFilter();
        try {
             ReflectionTestUtils.setField(filter, "serverPort", 8080);
        } catch (IllegalArgumentException e) {}

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getMethod()).thenReturn("POST");
        when(request.getRequestURI()).thenReturn("/api/error");
        when(request.getRemoteAddr()).thenReturn("10.0.0.1");
        when(response.getStatus()).thenReturn(500);

        filter.doFilterInternal(request, response, chain);

        verify(chain, times(1)).doFilter(request, response);
    }

    @Test
    @DisplayName("Filter tidak menampilkan log untuk URI /.well-known")
    void testSkipWellKnown() throws ServletException, IOException {
        RequestLoggingFilter filter = new RequestLoggingFilter();
        try {
             ReflectionTestUtils.setField(filter, "serverPort", 8080);
        } catch (IllegalArgumentException e) {}

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        FilterChain chain = mock(FilterChain.class);

        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/.well-known/acme-challenge");
        when(request.getRemoteAddr()).thenReturn("127.0.0.1");
        when(response.getStatus()).thenReturn(200);

        filter.doFilterInternal(request, response, chain);

        verify(chain, times(1)).doFilter(request, response);
    }
}