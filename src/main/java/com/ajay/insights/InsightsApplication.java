package com.ajay.insights;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@OpenAPIDefinition(
		info = @Info(
				title = "Insights API",
				version = "1.0",
				description = "API documentation for Insights services"
		)
)
@CrossOrigin(origins = "http://localhost:4200")
@SpringBootApplication
public class InsightsApplication {

	public static void main(String[] args) {
		SpringApplication.run(InsightsApplication.class, args);
	}

}
