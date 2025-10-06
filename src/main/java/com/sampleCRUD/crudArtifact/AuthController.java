package com.sampleCRUD.crudArtifact;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final com.sampleCRUD.crudArtifact.security.JwtService jwtService;

	public AuthController(com.sampleCRUD.crudArtifact.security.JwtService jwtService) {
		this.jwtService = jwtService;
	}

	public static class LoginRequest {
		public String username;
	}

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequest req) {
		String token = jwtService.generateToken(req.username == null ? "user" : req.username);
		return ResponseEntity.ok(new ApiResponse<>(true, "Token issued", token));
	}
}


