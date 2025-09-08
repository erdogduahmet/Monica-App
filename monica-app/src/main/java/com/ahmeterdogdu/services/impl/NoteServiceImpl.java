package com.ahmeterdogdu.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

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
	public Note createNoteForUser(Integer userId, Note note) {
		Optional<User> optional=userRepository.findById(userId);
		User dbUser=null;
		if (optional.isPresent()) {
			dbUser=optional.get();
		}
		
		note.setUser(dbUser);
		note.setCreatedAt(LocalDateTime.now());
		
		return noteRepository.save(note);
	}

	@Override
	public List<Note> getNotesByUser(Integer userId) {
		Optional<User> optional=userRepository.findById(userId);
		User dbUser=null;
		if (optional.isPresent()) {
			dbUser=optional.get();
		}
		
		return noteRepository.findByUser(dbUser);
	}

}
