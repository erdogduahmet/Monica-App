package com.ahmeterdogdu.services.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ahmeterdogdu.dto.EventDto;
import com.ahmeterdogdu.dto.EventDtoIU;
import com.ahmeterdogdu.dto.UserDto;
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
	public List<EventDto> getAllEvents() {
		return eventRepository.findAllWithRelations().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public EventDto saveEvent(EventDtoIU eventDtoIU) {
		EventDto eventDto=new EventDto();
		Event event=new Event();
		BeanUtils.copyProperties(eventDtoIU, event);
		Event dbEvent=eventRepository.save(event);
		BeanUtils.copyProperties(dbEvent, eventDto);
		return eventDto;
	}

	@Override
	public EventDto getEventById(Integer id) {
		 Event dbEvent=eventRepository.findByIdWithRelations(id).orElseThrow(() -> new RuntimeException("Event not found"));
		 return toDto(dbEvent);
		}

	@Override
	public boolean deleteEvent(Integer id) {
		Event dbEvent = eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
		eventRepository.delete(dbEvent);
		return true;
	}

	@Override
	public EventDto updateEvent(Integer id, EventDtoIU updateEventDtoIU) {
		Event dbEvent= eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
		dbEvent.setTitle(updateEventDtoIU.getTitle());
		dbEvent.setDate(updateEventDtoIU.getDate());
		dbEvent.setDescription(updateEventDtoIU.getDescription());
		
		Event updatedEvent=eventRepository.save(dbEvent);
		EventDto eventDto=new EventDto();
		BeanUtils.copyProperties(updatedEvent, eventDto);
		return eventDto;
	}

	@Override
	public EventDto addUserToEvent(Integer eventId, Integer userId) {
		Event dbEvent=eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
		User dbUser=userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
		dbEvent.getUsers().add(dbUser);
		EventDto eventDto=new EventDto();
		Event event=eventRepository.save(dbEvent);
		BeanUtils.copyProperties(event, eventDto);
		return eventDto;
	}
	
	private EventDto toDto(Event e) {
        EventDto dto = new EventDto();
        BeanUtils.copyProperties(e, dto);

        // e.getUsers() varsa kullanıcı DTO'larına dönüştürebilirsin:
        if (e.getUsers() != null) {
            List<UserDto> users = e.getUsers().stream()
                    .map(user -> {
                        UserDto ud = new UserDto();
                        BeanUtils.copyProperties(user, ud);
                        // not/event döngüsünü önlemek için sadeleştir
                        ud.setNotes(Collections.emptyList());
                        ud.setEvents(Collections.emptyList());
                        return ud;
                    }).collect(Collectors.toList());
            dto.setUsers(users);
        } else {
            dto.setUsers(Collections.emptyList());
        }

        return dto;
    }

}
