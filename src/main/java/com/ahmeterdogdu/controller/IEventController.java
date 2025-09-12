package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.dto.EventDto;
import com.ahmeterdogdu.dto.EventDtoIU;

public interface IEventController {
	
	public List<EventDto> getAllEvents();
	public EventDto saveEvent(EventDtoIU eventDtoIU);
	public EventDto getEventById(Integer id);
	public boolean deleteEvent(Integer id);
	public EventDto updateEvent(Integer id, EventDtoIU updateEventDtoIU);
	public EventDto addUserToEvent(Integer eventId,Integer userId);

}
