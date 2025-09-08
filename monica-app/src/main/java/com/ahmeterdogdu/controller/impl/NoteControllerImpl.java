package com.ahmeterdogdu.controller.impl;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmeterdogdu.controller.INoteController;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.services.INoteService;

@RequestMapping("/rest/api/monica/note")
@RestController
public class NoteControllerImpl implements INoteController {

	private INoteService noteService;
	
	public NoteControllerImpl(INoteService noteService) {
		this.noteService=noteService;
	}
	
	@DeleteMapping(path = "/delete/{id}")
	@Override
	public boolean deleteNote(@PathVariable(name = "id") Integer id) {
		return noteService.deleteNote(id);
	}

	@GetMapping(path = "/listByUser/{userId}")
	@Override
	public List<Note> getNotesByUser(@PathVariable(name = "userId") Integer userId) {
		return noteService.getNotesByUser(userId);
	}

	@PostMapping(path = "/createForUser/{userId}")
	@Override
	public Note createNoteForUser(@PathVariable(name = "userId") Integer userId, @RequestBody Note note) {
		return noteService.createNoteForUser(userId, note);
	}

}
