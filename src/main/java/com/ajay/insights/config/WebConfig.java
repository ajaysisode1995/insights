package com.ajay.insights.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration                                    // ✅ Fix 1: removed "text" prefix
public class WebConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {   // ✅ Fix 2: correct method name
                registry.addMapping("/**")                          // ✅ Fix 3: correct registry usage
                        .allowedOrigins("http://localhost:4200")    // ✅ Fix 4: actual CORS config
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };                                         // ✅ Fix 5: missing semicolon
    }
}
