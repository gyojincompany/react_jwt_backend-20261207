package com.gyojincompany.jwtboard.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.jwtboard.dto.SignupRequestDto;
import com.gyojincompany.jwtboard.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final UserService userService;
	
	//회원가입요청
	@PostMapping("/signup")
	public ResponseEntity<String> signup(@Valid @RequestBody SignupRequestDto sdto) {
		
		userService.singup(sdto.getUsername(), sdto.getPassword());
		
		return ResponseEntity.ok("회원가입 성공");
		
	}
	

}
