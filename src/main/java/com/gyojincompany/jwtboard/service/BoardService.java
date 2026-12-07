package com.gyojincompany.jwtboard.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gyojincompany.jwtboard.dto.BoardRequestDto;
import com.gyojincompany.jwtboard.dto.BoardResponseDto;
import com.gyojincompany.jwtboard.entity.Board;
import com.gyojincompany.jwtboard.entity.SiteUser;
import com.gyojincompany.jwtboard.repository.BoardRepository;
import com.gyojincompany.jwtboard.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardRepository boardRepository;
	private final UserRepository userRepository;	
	
	//모든 글 가져오기
	public List<BoardResponseDto> getList() {
		return boardRepository.findAll()
				.stream()
				.map(BoardResponseDto::new)
				.toList(); //Board 엔티티를 BoardResponseDto로 변경
	}
	
	//특정 id로 글 하나 가져오기
	public BoardResponseDto getDetail(Long id) {
		Board board = boardRepository.findById(id).orElseThrow(() ->
			new IllegalArgumentException("게시글이 없습니다.")				
				);
		return new BoardResponseDto(board); //Board 엔티티가 BoardResponseDto로 변환되어 반환
	}
	
	//게시글 쓰기
	public void create(BoardRequestDto bDto, String username) {
		SiteUser user = userRepository.findByUsername(username).orElseThrow(()->
				new IllegalArgumentException("회원이 없습니다.")
		);
		
		Board board = new Board();
		
		board.setTitle(bDto.getTitle());
		board.setContent(bDto.getContent());
		board.setAuthor(user);
		
		boardRepository.save(board);
		
	}
	
	//게시글 수정
	public void update(Long id, BoardRequestDto bDto, String username) {
		
		Board board = boardRepository.findById(id)
				.orElseThrow(()->
					new IllegalArgumentException("해당 게시글이 없습니다.")
			); //기존 글 불러오기
		
		if(!board.getAuthor().getUsername().equals(username)) {
			throw new IllegalArgumentException("작성자만 수정 또는 삭제할 수 있습니다.");
		}
		
		board.setTitle(bDto.getTitle());
		board.setContent(bDto.getContent());		
	}
	
	//게시글 삭제
	public void delete(Long id, String username) {
		Board board = boardRepository.findById(id)
				.orElseThrow(()->
					new IllegalArgumentException("해당 게시글이 없습니다.")
			); //기존 글 불러오기
		
		if(!board.getAuthor().getUsername().equals(username)) {
			throw new IllegalArgumentException("작성자만 수정 또는 삭제할 수 있습니다.");
		}
		
		boardRepository.delete(board);
	}
	
	
	
	
	
}
