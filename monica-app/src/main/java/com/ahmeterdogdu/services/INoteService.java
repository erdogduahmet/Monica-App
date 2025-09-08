package com.ahmeterdogdu.services;

import java.util.List;

import com.ahmeterdogdu.entities.Note;

public interface INoteService {
	
	public List<Note> getNotesByUser(Integer userId);
	public Note createNoteForUser(Integer userId,Note note);
	public boolean deleteNote(Integer id);

}
