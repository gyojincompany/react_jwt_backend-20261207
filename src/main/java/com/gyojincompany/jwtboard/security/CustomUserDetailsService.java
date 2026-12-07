package com.gyojincompany.jwtboard.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gyojincompany.jwtboard.entity.SiteUser;
import com.gyojincompany.jwtboard.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	
	private final UserRepository userRepository;
	
	
	//로그인한 사용자을 DB에서 검색해서 SpringSecurity가 사용할 사용자 정보로 변환
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		SiteUser user = userRepository.findByUsername(username).orElseThrow(()->
				new UsernameNotFoundException("회원을 찾을 수 없습니다.")
				);
		
		return User.builder()
				.username(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build()				
				;
	}
	
	
	

}
