package com.gyojincompany.jwtboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.jwtboard.entity.SiteUser;
import java.util.Optional;


public interface UserRepository extends JpaRepository<SiteUser, Long>{
	
	Optional<SiteUser> findByUsername(String username); //아이디로 회원 검색
	
	boolean existsByUsername(String username); //아이디 중복 여부 확인
	
}
