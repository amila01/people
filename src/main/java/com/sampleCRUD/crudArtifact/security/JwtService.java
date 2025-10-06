package com.sampleCRUD.crudArtifact.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${app.jwt.secret}")
	private String secret;

	@Value("${app.jwt.ttlMs:3600000}")
	private long ttlMs;

	public String generateToken(String subject) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + ttlMs);
		return Jwts.builder()
			.setSubject(subject)
			.setIssuedAt(now)
			.setExpiration(exp)
			.signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)), SignatureAlgorithm.HS256)
			.compact();
	}

	public String validateAndGetSubject(String token) {
		return Jwts.parserBuilder()
			.setSigningKey(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)))
			.build()
			.parseClaimsJws(token)
			.getBody()
			.getSubject();
	}
}


