package com.devsoftec.jaap.shared.infrastructure.rest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry
					.addMapping("/**") // Allow all endpoints
					.allowedOrigins("http://localhost:4200", "http://localhost:80", "http://localhost") // Angular
					// frontend
					// URLs
					.allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // Allow HTTP methods
					.allowedHeaders("*") // Allow all headers
					.allowCredentials(true); // Allow sending credentials like cookies
			}
		};
	}
}
