package com.example.Resume.Checker;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Serves files from /resumes/ folder on your local machine
        registry.addResourceHandler("/resumes/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/resumes/");
    }
}
