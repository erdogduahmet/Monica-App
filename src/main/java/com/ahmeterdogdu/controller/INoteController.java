package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.dto.NoteDto;
import com.ahmeterdogdu.dto.NoteDtoIU;

public interface INoteController {
	
	
	public List<NoteDto> getNotesByUser(Integer userId);
	public NoteDto createNoteForUser(Integer userId,NoteDtoIU noteDtoIU);
	public boolean deleteNote(Integer id);

}
