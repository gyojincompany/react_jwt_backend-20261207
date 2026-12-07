package com.gyojincompany.jwtboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.jwtboard.entity.Board;

public interface BoardRepository extends JpaRepository<Board, Long>{
	
}
