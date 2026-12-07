package com.gyojincompany.jwtboard.dto;

import com.gyojincompany.jwtboard.entity.Board;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardResponseDto {
	
	private Long id;
	private String title;
	private String content;
	private String author; //작성자
	
	public BoardResponseDto(Board board) {
		this.id = board.getId();
		this.title = board.getTitle();
		this.content = board.getContent();
		this.author = board.getAuthor().getUsername();
	}
	
}
