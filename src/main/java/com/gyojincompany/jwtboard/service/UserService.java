package com.gyojincompany.jwtboard.service;



import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gyojincompany.jwtboard.entity.SiteUser;
import com.gyojincompany.jwtboard.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder; 
	
	//회원가입 메소드
	public void singup(String username, String password) {
		
		if(userRepository.existsByUsername(username)) { 
			//이미 사용중인 아이디를 확인->true->이미 해당 아이디가 존재->회원가입 x
			throw new IllegalArgumentException("이미 사용 중인 아이디 입니다.");			
		}
		
		SiteUser user = new SiteUser();
		user.setUsername(username);
		
		//비밀번호 암호화
		user.setPassword(passwordEncoder.encode(password));
		
		user.setRole("USER"); //회원 권한 추가(user, admin)
		
		userRepository.save(user);
	}
	

}
