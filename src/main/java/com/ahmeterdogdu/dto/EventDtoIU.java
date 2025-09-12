package com.ahmeterdogdu.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventDtoIU {

	private String title;
	
	private LocalDateTime date;
	
	private String description;
}
