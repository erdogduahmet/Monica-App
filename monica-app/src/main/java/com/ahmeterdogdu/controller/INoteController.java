package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.entities.Note;

public interface INoteController {
	
	
	public List<Note> getNotesByUser(Integer userId);
	public Note createNoteForUser(Integer userId,Note note);
	public boolean deleteNote(Integer id);

}
