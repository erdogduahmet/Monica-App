package com.ahmeterdogdu.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.entities.User;
import com.ahmeterdogdu.repository.EventRepository;
import com.ahmeterdogdu.repository.UserRepository;
import com.ahmeterdogdu.services.IEventService;

@Service
public class EventServiceImpl implements IEventService {

	private EventRepository eventRepository;
	private UserRepository userRepository;
	
	public EventServiceImpl(EventRepository eventRepository,UserRepository userRepository) {
		this.eventRepository=eventRepository;
		this.userRepository=userRepository;
	}
	
	@Override
	public List<Event> getAllEvents() {
		return eventRepository.findAll();
	}

	@Override
	public Event saveEvent(Event event) {
		return eventRepository.save(event);
	}

	@Override
	public Event getEventById(Integer id) {
		 Event dbEvent=eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
		 return dbEvent;
		}

	@Override
	public boolean deleteEvent(Integer id) {
		Event dbEvent = getEventById(id);
		eventRepository.delete(dbEvent);
		return true;
	}

	@Override
	public Event updateEvent(Integer id, Event updateEvent) {
		Event dbEvent= getEventById(id);
		dbEvent.setTitle(updateEvent.getTitle());
		dbEvent.setDate(updateEvent.getDate());
		dbEvent.setDescription(updateEvent.getDescription());
		
		return eventRepository.save(dbEvent);
	}

	@Override
	public Event addUserToEvent(Integer eventId, Integer userId) {
		Event dbEvent=getEventById(eventId);
		User dbUser=userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
		dbEvent.getUsers().add(dbUser);
		return eventRepository.save(dbEvent);
	}

}
