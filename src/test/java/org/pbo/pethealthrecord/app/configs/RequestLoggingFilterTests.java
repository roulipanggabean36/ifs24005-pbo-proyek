package org.pbo.pethealthrecord.app.configs;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RequestLoggingFilterTests {

    @InjectMocks RequestLoggingFilter filter;
    @Mock HttpServletRequest request;
    @Mock HttpServletResponse response;
    @Mock FilterChain chain;

    @Test
    void testDoFilter() throws Exception {
        // Jalankan filter
        filter.doFilter(request, response, chain);

        // Pastikan filter melanjutkan request ke rantai berikutnya
        verify(chain).doFilter(request, response);
    }
}