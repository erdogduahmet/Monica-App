package com.ahmeterdogdu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;

@Repository
public interface NoteRepository extends JpaRepository<Note, Integer> {

	
public List<Note> findByUser(User user);
}
