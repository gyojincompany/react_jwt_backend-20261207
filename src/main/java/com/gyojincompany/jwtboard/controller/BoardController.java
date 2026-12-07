package com.gyojincompany.jwtboard.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.jwtboard.dto.BoardRequestDto;
import com.gyojincompany.jwtboard.dto.BoardResponseDto;
import com.gyojincompany.jwtboard.service.BoardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/board")
@RequiredArgsConstructor
public class BoardController {
	
	private final BoardService boardService;
	
	//게시글 전체 목록 보기
	@GetMapping
	public List<BoardResponseDto> getList() {
		return boardService.getList();
	}
	
	//게시글 상세보기
	@GetMapping("/{id}")
	public BoardResponseDto getDetail(@PathVariable("id") Long id) {
		return boardService.getDetail(id);
	}
	
	//게시글 작성
	@PostMapping
	public ResponseEntity<String> create(@RequestBody BoardRequestDto bDto, Authentication auth) {
		boardService.create(bDto, auth.getName());
		
		return ResponseEntity.ok("게시글 작성 성공");
	}	
	
	//게시글 수정
	@PutMapping("/{id}")
	public ResponseEntity<String> update(
			@PathVariable("id") Long id,
			@RequestBody BoardRequestDto bDto,
			Authentication auth) {
		
		boardService.update(id, bDto, auth.getName());
		
		return ResponseEntity.ok("게시글 수정 성공");
		
	}
	
	//게시글 삭제
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(
			@PathVariable("id") Long id,			
			Authentication auth) {
		
		boardService.delete(id, auth.getName());
		
		return ResponseEntity.ok("게시글 삭제 성공");
		
	}
	
	
}
