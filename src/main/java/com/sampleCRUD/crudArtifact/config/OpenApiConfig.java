package com.sampleCRUD.crudArtifact.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI apiInfo() {
		final String bearerKey = "bearerAuth";
		return new OpenAPI()
			.components(new Components()
				.addSecuritySchemes(bearerKey, new SecurityScheme()
					.type(SecurityScheme.Type.HTTP)
					.scheme("bearer")
					.bearerFormat("JWT")
				)
			)
			.addSecurityItem(new SecurityRequirement().addList(bearerKey))
			.info(new Info()
				.title("crudArtifact API")
				.description("People CRUD API with MongoDB")
				.version("v1.0.0")
				.contact(new Contact().name("Team").email("team@example.com"))
			);
	}
}


