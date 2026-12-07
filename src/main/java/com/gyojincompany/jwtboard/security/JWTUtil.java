package com.gyojincompany.jwtboard.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

//jwt 토큰을 생성해주는 클래스
@Component
public class JWTUtil {
	
	private final SecretKey key;
	private final long expiration;
	
	public JWTUtil(			
			@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration}") long expiration) {
	
		this.key = Keys.hmacShaKeyFor(
			secret.getBytes(StandardCharsets.UTF_8)	
		);				
		this.expiration = expiration;
	}
	
	// JWT 토큰 생성
	public String createToken(String username, String role) {
		
		//토큰의 유효기간(30분)
		Date now = new Date(); //현재시간
		Date expiredDate = new Date(now.getTime() + expiration); //현재시간 + 30분
		
		return Jwts.builder()
				.subject(username)
				.claim("role", role)
				.issuedAt(now)
				.expiration(expiredDate)
				.signWith(key)
				.compact();
	}
	
	
	
}
