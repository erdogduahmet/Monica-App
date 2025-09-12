package com.ahmeterdogdu.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ahmeterdogdu.dto.NoteDto;
import com.ahmeterdogdu.dto.NoteDtoIU;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;
import com.ahmeterdogdu.repository.NoteRepository;
import com.ahmeterdogdu.repository.UserRepository;
import com.ahmeterdogdu.services.INoteService;

@Service
public class NoteServiceImpl implements INoteService {

	private NoteRepository noteRepository;
	private UserRepository userRepository;
	
	public NoteServiceImpl(NoteRepository noteRepository,UserRepository userRepository) {
		this.noteRepository=noteRepository;
		this.userRepository=userRepository;
	}

	@Override
	public boolean deleteNote(Integer id) {
		Note note=noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
		
		noteRepository.delete(note);
		return true;
		}
		


	@Override
	public NoteDto createNoteForUser(Integer userId, NoteDtoIU noteDtoIU) {
		Optional<User> optional=userRepository.findById(userId);
		User dbUser=null;
		if (optional.isPresent()) {
			dbUser=optional.get();
		}
		NoteDto noteDto=new NoteDto();
		Note note=new Note();
		BeanUtils.copyProperties(noteDtoIU, note);
		note.setUser(dbUser);
		note.setCreatedAt(LocalDateTime.now());
		Note dbNote=new Note();
		dbNote=noteRepository.save(note);
		BeanUtils.copyProperties(dbNote, noteDto);
		return noteDto;
	}

	@Override
	public List<NoteDto> getNotesByUser(Integer userId) {
		 return noteRepository.findAllByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
	}
	
	private NoteDto toDto(Note n) {
        NoteDto dto = new NoteDto();
        BeanUtils.copyProperties(n, dto);
        // NoteDto içinde user yerine userId koyduysan:
        // dto.setUserId(n.getUser() != null ? n.getUser().getId() : null);
        return dto;
    }

}
