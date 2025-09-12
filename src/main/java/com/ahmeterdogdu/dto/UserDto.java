package com.ahmeterdogdu.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	private String firstName;
	
	private String lastName;
	
	private String eMail;
	
	private List<NoteDto> notes;
	
	private List<EventDto> events;
}
