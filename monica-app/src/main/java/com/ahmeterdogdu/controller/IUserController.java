package com.ahmeterdogdu.controller;

import java.util.List;

import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;

public interface IUserController {
	
	public User addUser(User user);
	public User updateUser(Integer id, User updateUser);
	public boolean deleteUser(Integer id);
	public List<User> getAllUsers();
	public User getUserById(Integer id);
	
	public User getUserByEMail(String eMail);
	public List<Note> getUserNotes(Integer userId);
	public List<Event> getUserEvents(Integer userId);

}
