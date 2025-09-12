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
import com.ahmeterdogdu.dto.EventDto;
import com.ahmeterdogdu.dto.NoteDto;
import com.ahmeterdogdu.dto.UserDto;
import com.ahmeterdogdu.dto.UserDtoIU;
import com.ahmeterdogdu.services.IUserService;

@RestController
@RequestMapping(path = "/rest/api/monica/user")
public class UserControllerImpl implements IUserController {

	@Autowired
	private IUserService userService;
	
	@PostMapping(path = "/add")
	@Override
	public UserDto addUser(@RequestBody UserDtoIU userDtoIU) {
		return userService.addUser(userDtoIU);
	}

	@PutMapping(path = "/update/{id}")
	@Override
	public UserDto updateUser(@PathVariable(name = "id") Integer id, @RequestBody UserDtoIU updateUserDtoIU) {
		return userService.updateUser(id, updateUserDtoIU);
	}

	@DeleteMapping(path = "/delete/{id}")
	@Override
	public boolean deleteUser(@PathVariable(name = "id") Integer id) {
		return userService.deleteUser(id);
	}

	@GetMapping(path = "/list")
	@Override
	public List<UserDto> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping(path = "/list/{id}")
	@Override
	public UserDto getUserById(@PathVariable(name = "id") Integer id) {
		return userService.getUserById(id);
	}
	
	@GetMapping(path = "/getUserByeMail/{eMail}")
	@Override
	public UserDto getUserByEMail(@PathVariable(name = "eMail") String eMail) {
		return userService.getUserByEmail(eMail);
	}

	@GetMapping(path = "/list/{id}/getUserNotes")
	@Override
	public List<NoteDto> getUserNotes(@PathVariable(name = "id") Integer userId) {
		return userService.getUserNotes(userId);
	}

	@GetMapping(path = "/list/{id}/getUserEvents")
	@Override
	public List<EventDto> getUserEvents(@PathVariable(name = "id") Integer userId) {
		return userService.getUserEvents(userId);
	}

}
