package com.ahmeterdogdu.services.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmeterdogdu.dto.EventDto;
import com.ahmeterdogdu.dto.NoteDto;
import com.ahmeterdogdu.dto.UserDto;
import com.ahmeterdogdu.dto.UserDtoIU;
import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;
import com.ahmeterdogdu.repository.UserRepository;
import com.ahmeterdogdu.services.IUserService;

@Service
public class UserServiceImpl implements IUserService {


	@Autowired
	private UserRepository userRepository;

	
	@Override
	public UserDto addUser(UserDtoIU userDtoIU) {
		User user=new User();
		BeanUtils.copyProperties(userDtoIU, user);
		User dbUser= userRepository.save(user);
		UserDto userDto= new UserDto();
		BeanUtils.copyProperties(dbUser, userDto);
		return userDto;
		
		
	}

	@Override
	public UserDto updateUser(Integer id, UserDtoIU updateUserDtoIU) {
		User dbUser= userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
			dbUser.setFirstName(updateUserDtoIU.getFirstName());
			dbUser.setLastName(updateUserDtoIU.getLastName());
			dbUser.setEMail(updateUserDtoIU.getEMail());
			dbUser.setPhone(updateUserDtoIU.getPhone());
			
			User updatedUser=userRepository.save(dbUser);
			UserDto userDto=new UserDto();
			BeanUtils.copyProperties(updatedUser, userDto);
			
			return userDto;
	}

	@Override
	public boolean deleteUser(Integer id) {
		if (userRepository.existsById(id)) {
			userRepository.deleteById(id);
			return true;
		}	
		return false;
	}
	
	@Override
	public List<UserDto> getAllUsers() {
		return userRepository.findAllWithRelations().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public UserDto getUserById(Integer id) {
		
		User dbUser=userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
		UserDto userDto=new UserDto();
		BeanUtils.copyProperties(dbUser, userDto);
		return toDto(dbUser);
	}

	@Override
	public UserDto getUserByEmail(String eMail) {
		User dbUser= userRepository.findByeMail(eMail).orElseThrow(() -> new RuntimeException("User not found with email " + eMail));
		UserDto userDto=new UserDto();
		BeanUtils.copyProperties(dbUser, userDto);
		return userDto;
	}

	@Override
	public List<NoteDto> getUserNotes(Integer userId) {
		List<NoteDto> noteList=new ArrayList<>();
		noteList=getUserById(userId).getNotes();
		return noteList;
		
	}

	@Override
	public List<EventDto> getUserEvents(Integer userId) {
		return getUserById(userId).getEvents();
	}
	
	// /* ----------------- yardımcı dönüşüm metodları ----------------- */
	private UserDto toDto(User user) {
        UserDto dto = new UserDto();
        BeanUtils.copyProperties(user, dto); // basit alanlar

        // Notları dönüştür
        if (user.getNotes() != null) {
            List<NoteDto> notes = user.getNotes().stream()
                    .map(this::noteToDto)    // noteToDto metodu da aynı sınıfta olmalı
                    .collect(Collectors.toList());
            dto.setNotes(notes);
        } else {
            dto.setNotes(Collections.emptyList());
        }

        // Eventleri dönüştür
        if (user.getEvents() != null) {
            List<EventDto> events = user.getEvents().stream()
                    .map(this::eventToDto)   // eventToDto metodu da aynı sınıfta olmalı
                    .collect(Collectors.toList());
            dto.setEvents(events);
        } else {
            dto.setEvents(Collections.emptyList());
        }

        return dto;
    }

    private NoteDto noteToDto(Note note) {
        NoteDto dto = new NoteDto();
        BeanUtils.copyProperties(note, dto);
        // dikkat: NoteDto içinde user yerine userId tutuyorsan dto.setUserId(...)
        return dto;
    }

    private EventDto eventToDto(Event event) {
        EventDto dto = new EventDto();
        BeanUtils.copyProperties(event, dto);
        // eğer EventDto içinde kullanıcı listesi istiyorsan onu da dönüştür
        return dto;
    }

}
