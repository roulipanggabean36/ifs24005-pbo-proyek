package org.pbo.pethealthrecord.app.configs;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.interceptors.AuthInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;

@ExtendWith(MockitoExtension.class)
public class WebMvcConfigTests {

    @Mock
    private AuthInterceptor authInterceptor;

    @InjectMocks
    private WebMvcConfig webMvcConfig;

    @Mock
    private InterceptorRegistry registry;
    
    @Mock
    private InterceptorRegistration registration; 

    @Test
    @DisplayName("Memastikan AuthInterceptor didaftarkan dan memiliki aturan path yang benar")
    void testAuthInterceptorRegistrationAndPathRules() {
        // Mocking behavior
        when(registry.addInterceptor(any())).thenReturn(registration);
        when(registration.addPathPatterns(any(String[].class))).thenReturn(registration);
        when(registration.excludePathPatterns(any(String[].class))).thenReturn(registration);
        
        // Execute method
        webMvcConfig.addInterceptors(registry);

        // Verify Registration
        verify(registry, times(1)).addInterceptor(authInterceptor);
        verify(registration, times(1)).addPathPatterns("/api/**"); 
        
        // PERBAIKAN KRITIS: 
        // Daftar ini HARUS persis sama dengan yang ada di WebMvcConfig.java
        verify(registration, times(1)).excludePathPatterns(
            "/api/auth/**", 
            "/error", 
            "/static/**",
            "/css/**",
            "/js/**",
            "/images/**",
            "/uploads/**"
        );
    }
}