package com.gyojincompany.jwtboard.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.jwtboard.dto.LoginRequestDto;
import com.gyojincompany.jwtboard.dto.LoginResponseDto;
import com.gyojincompany.jwtboard.dto.SignupRequestDto;
import com.gyojincompany.jwtboard.security.JWTUtil;
import com.gyojincompany.jwtboard.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final JWTUtil jwtUtil;
	
	//회원가입요청
	@PostMapping("/signup")
	public ResponseEntity<String> signup(@Valid @RequestBody SignupRequestDto sdto) {
		
		userService.singup(sdto.getUsername(), sdto.getPassword());
		
		return ResponseEntity.ok("회원가입 성공");		
	}
	
	//로그인 요청
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDto loginDto) {
		try {
			
			//사용자가 입력한 아이디와 비밀번호를 확인하는 과정
			Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginDto.getUsername(), 
						loginDto.getPassword()
					)
			);
			
			//아이디와 비번 인증에 성공 후 사용자를 조회
			String username = authentication.getName();
			
			//인증 후 권한 문자열만 가져오기
			String role = authentication.getAuthorities()
			.iterator().next().getAuthority()
			.replace("ROLE_", ""); //ROLE_ 문자열 제거하고 USER 만 가져오기
			
			//토큰 생성 후 전달
			String token = jwtUtil.createToken(username, role);
			
			return ResponseEntity.ok(
					new LoginResponseDto(token, username)
			);
					
			
		} catch(Exception e) {
			return ResponseEntity.status(401)
					.body("아이디 또는 비밀번호가 올바르지 않습니다.");
		}
	}
	
	
	@GetMapping("/me") //리액트에서 me를 호출하면 현재 로그인 중인 사용자의 username이 반환
	public ResponseEntity<?> getMe(Authentication authentication) {
		return ResponseEntity.ok(
				Map.of("username",authentication.getName())
			);
	}

}
