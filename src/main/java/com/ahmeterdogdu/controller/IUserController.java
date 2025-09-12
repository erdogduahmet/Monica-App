package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.dto.EventDto;
import com.ahmeterdogdu.dto.NoteDto;
import com.ahmeterdogdu.dto.UserDto;
import com.ahmeterdogdu.dto.UserDtoIU;

public interface IUserController {
	
	public UserDto addUser(UserDtoIU userDtoIU);
	public UserDto updateUser(Integer id, UserDtoIU updateUserDtoIU);
	public boolean deleteUser(Integer id);
	public List<UserDto> getAllUsers();
	public UserDto getUserById(Integer id);
	
	public UserDto getUserByEMail(String eMail);
	public List<NoteDto> getUserNotes(Integer userId);
	public List<EventDto> getUserEvents(Integer userId);

}
