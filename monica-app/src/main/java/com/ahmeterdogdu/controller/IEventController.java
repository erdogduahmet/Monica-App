package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.entities.Event;

public interface IEventController {
	
	public List<Event> getAllEvents();
	public Event saveEvent(Event event);
	public Event getEventById(Integer id);
	public boolean deleteEvent(Integer id);
	public Event updateEvent(Integer id, Event updateEvent);
	public Event addUserToEvent(Integer eventId,Integer userId);

}
