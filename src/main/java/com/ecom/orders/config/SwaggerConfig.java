package com.ecom.orders.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(new Info().title("Order Service API").version("v1")
						.description("API documentation for Order Service")
						.contact(new Contact().name("Your Company").email("support@ecom.com")
								.url("https://www.ecom.com")))
				.externalDocs(
						new ExternalDocumentation().description("Full API Guide").url("https://www.ecom.com/docs"));
	}
}
