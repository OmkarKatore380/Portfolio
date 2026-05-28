package com.example.Portfolio.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Serves uploaded files at /uploads/** from the external uploads directory.
 * WebJars (/webjars/**) are handled automatically by Spring Boot —
 * no manual registration needed.
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Value("${portfolio.upload.dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Serve uploaded user files (profile photos, project thumbnails)
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadDir);

        // Serve static assets from classpath (css, js, images)
        // Spring Boot does this automatically, but explicit registration
        // ensures it works even if the default is overridden.
        registry.addResourceHandler("/assets/**")
                .addResourceLocations("classpath:/static/assets/");

        // Serve WebJar resources (Bootstrap CSS/JS, Bootstrap Icons)
        // webjars-locator-core handles version-agnostic paths automatically.
        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/");
    }
}