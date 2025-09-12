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
public class EventDto {

	private int id;
	
	private String title;
	
	private String description;
	
	private List<UserDto> users;
}
