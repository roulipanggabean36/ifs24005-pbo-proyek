package org.pbo.pethealthrecord.app.configs;

import org.pbo.pethealthrecord.app.interceptors.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/api/**") // Amankan semua API
                .excludePathPatterns(
                        "/api/auth/**",    // Login/Register bebas akses
                        "/error",          // Halaman error Spring Boot bebas akses
                        "/static/**",      // Folder static (jika ada custom mapping)
                        "/css/**",         // CSS bebas akses
                        "/js/**",          // JS bebas akses
                        "/images/**",      // Gambar bebas akses
                        "/uploads/**"      // Gambar uploadan bebas akses
                );
    }
}