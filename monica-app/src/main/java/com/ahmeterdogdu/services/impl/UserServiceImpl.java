package com.ahmeterdogdu.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmeterdogdu.entities.Event;
import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;
import com.ahmeterdogdu.repository.UserRepository;
import com.ahmeterdogdu.services.IUserService;

@Service
public class UserServiceImpl implements IUserService {

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public User addUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User updateUser(Integer id, User updateUser) {
		User dbUser= getUserById(id);
			dbUser.setFirstName(updateUser.getFirstName());
			dbUser.setLastName(updateUser.getLastName());
			dbUser.setEMail(updateUser.getEMail());
			dbUser.setPhone(updateUser.getPhone());
			
			return userRepository.save(dbUser);
	}

	@Override
	public boolean deleteUser(Integer id) {
		if (userRepository.existsById(id)) {
			userRepository.deleteById(id);
			return true;
		}	
		return false;
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Integer id) {
		User dbUser=userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
		return dbUser;
			
	}

	@Override
	public User getUserByEmail(String eMail) {
		return userRepository.findByeMail(eMail).orElseThrow(() -> new RuntimeException("User not found with email " + eMail));
	}

	@Override
	public List<Note> getUserNotes(Integer userId) {
		return getUserById(userId).getNotes();
	}

	@Override
	public List<Event> getUserEvents(Integer userId) {
		return getUserById(userId).getEvents();
	}

}
