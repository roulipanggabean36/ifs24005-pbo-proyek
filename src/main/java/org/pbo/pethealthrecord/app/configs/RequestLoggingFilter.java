package org.pbo.pethealthrecord.app.configs;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
                                    throws ServletException, IOException {

        long start = System.currentTimeMillis();
        
        // Melanjutkan pemrosesan request (memanggil Controller/Service)
        // Catatan: filterChain.doFilter harus dieksekusi sebelum logging akhir.
        filterChain.doFilter(request, response);
        
        long duration = System.currentTimeMillis() - start;

        // Logika pencarian Stack Trace yang salah dihapus.
        // Mencoba mendapatkan origin dari stack trace pada titik ini 
        // tidak akan menemukan Controller/Service yang benar.
        
        // Pengecualian logging untuk path umum (misalnya health checks atau metadata)
        if (!request.getRequestURI().startsWith("/.well-known") && 
            !request.getRequestURI().startsWith("/error")) {
            
            // Log informasi request, status respons, dan waktu pemrosesan
            log.info("Request Completed | Method: {} | URI: {} | Status: {} | Time: {}ms", 
                     request.getMethod(), 
                     request.getRequestURI(), 
                     response.getStatus(), 
                     duration);
        }
    }
}