package com.sampleCRUD.crudArtifact.util;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import com.sampleCRUD.crudArtifact.CrudArtifactApplication;
import com.sampleCRUD.crudArtifact.security.JwtService;

public class TokenGenerator {

	public static void main(String[] args) {
		String username = args != null && args.length > 0 ? args[0] : "user";
		ConfigurableApplicationContext ctx = new SpringApplicationBuilder(CrudArtifactApplication.class)
			.web(WebApplicationType.NONE)
			.run();
		try {
			JwtService jwtService = ctx.getBean(JwtService.class);
			String token = jwtService.generateToken(username);
			System.out.println("my token is " + token);
		} finally {
			ctx.close();
		}
	}
}


