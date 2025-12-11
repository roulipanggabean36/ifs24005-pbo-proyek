package org.pbo.pethealthrecord.app.configs;

import org.pbo.pethealthrecord.app.interceptors.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    // Mengambil nilai app.upload.dir dari application.properties
    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Halaman yang wajib login
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/pet/**", "/profile/**");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Agar folder upload bisa diakses via URL /uploads/...
        String absolutePath = Paths.get(uploadDir).toAbsolutePath().toUri().toString();
        
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(absolutePath);
    }
}