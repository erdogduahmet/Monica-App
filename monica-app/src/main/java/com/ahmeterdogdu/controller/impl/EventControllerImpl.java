package com.ahmeterdogdu.controller.impl;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmeterdogdu.controller.IEventController;
import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.services.IEventService;

@RequestMapping("/rest/api/monica/event")
@RestController
public class EventControllerImpl implements IEventController {

	private IEventService eventService;
	
	public EventControllerImpl(IEventService eventService) {
		this.eventService=eventService;
	}
	
	@GetMapping(path = "/list")
	@Override
	public List<Event> getAllEvents() {
		return eventService.getAllEvents();
	}

	@PostMapping(path = "/save")
	@Override
	public Event saveEvent(@RequestBody Event event) {
		return eventService.saveEvent(event);
	}

	@GetMapping(path = "/list/{id}")
	@Override
	public Event getEventById(@PathVariable(name = "id") Integer id) {
		return eventService.getEventById(id);
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public boolean deleteEvent(@PathVariable(name = "id") Integer id) {
		return eventService.deleteEvent(id);
	}

	@PutMapping(path = "update/{id}")
	@Override
	public Event updateEvent(@PathVariable(name = "id") Integer id, @RequestBody Event updateEvent) {
		return eventService.updateEvent(id, updateEvent);
	}

	@PostMapping(path = "/addUserToEvent/{eventId}/users/{userId}")
	@Override
	public Event addUserToEvent(@PathVariable(name = "eventId") Integer eventId,
			@PathVariable(name = "userId") Integer userId) {
		return eventService.addUserToEvent(eventId, userId);
	}

}
