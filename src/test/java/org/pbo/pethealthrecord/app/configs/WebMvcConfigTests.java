package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.interceptors.AuthInterceptor;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WebMvcConfigTests {

    @InjectMocks WebMvcConfig webMvcConfig;
    @Mock AuthInterceptor authInterceptor;
    @Mock InterceptorRegistry interceptorRegistry;
    @Mock ResourceHandlerRegistry resourceHandlerRegistry;
    @Mock InterceptorRegistration interceptorRegistration;
    @Mock ResourceHandlerRegistration resourceHandlerRegistration;

    @Test
    void testAddInterceptors() {
        // Mocking rantai pemanggilan method
        when(interceptorRegistry.addInterceptor(any())).thenReturn(interceptorRegistration);

        webMvcConfig.addInterceptors(interceptorRegistry);

        // Verifikasi AuthInterceptor didaftarkan
        verify(interceptorRegistry).addInterceptor(authInterceptor);
        verify(interceptorRegistration).addPathPatterns(anyString(), anyString());
    }

    @Test
    void testAddResourceHandlers() {
        // Inject nilai properti secara manual
        ReflectionTestUtils.setField(webMvcConfig, "uploadDir", "./uploads");

        when(resourceHandlerRegistry.addResourceHandler(anyString())).thenReturn(resourceHandlerRegistration);

        webMvcConfig.addResourceHandlers(resourceHandlerRegistry);

        // Verifikasi path upload didaftarkan
        verify(resourceHandlerRegistry).addResourceHandler("/uploads/**");
    }
}