package com.ahmeterdogdu.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmeterdogdu.controller.IUserController;
import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;
import com.ahmeterdogdu.services.IUserService;

@RestController
@RequestMapping(path = "/rest/api/monica/user")
public class UserControllerImpl implements IUserController {

	@Autowired
	private IUserService userService;
	
	@PostMapping(path = "/add")
	@Override
	public User addUser(@RequestBody User user) {
		return userService.addUser(user);
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public User updateUser(@PathVariable(name = "id") Integer id, @RequestBody User updateUser) {
		return userService.updateUser(id, updateUser);
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public boolean deleteUser(@PathVariable(name = "id") Integer id) {
		return userService.deleteUser(id);
	}

	@GetMapping(path = "/list")
	@Override
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping(path = "/list/{id}")
	@Override
	public User getUserById(@PathVariable(name = "id") Integer id) {
		return userService.getUserById(id);
	}
	
	@GetMapping(path = "/getUserByeMail/{eMail}")
	@Override
	public User getUserByEMail(@PathVariable(name = "eMail") String eMail) {
		return userService.getUserByEmail(eMail);
	}

	@GetMapping(path = "/list/{id}/getUserNotes")
	@Override
	public List<Note> getUserNotes(@PathVariable(name = "id") Integer userId) {
		return userService.getUserNotes(userId);
	}

	@GetMapping(path = "/list/{id}/getUserEvents")
	@Override
	public List<Event> getUserEvents(@PathVariable(name = "id") Integer userId) {
		return userService.getUserEvents(userId);
	}

}
