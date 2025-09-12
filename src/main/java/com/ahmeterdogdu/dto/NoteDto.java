package com.ahmeterdogdu.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoteDto {
	
	private int id;
	
	private String content;
	
//	@JsonIgnoreProperties("notes")
//	private UserDto user;

}
