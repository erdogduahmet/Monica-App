package com.ahmeterdogdu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.Note;
import com.ahmeterdogdu.entities.User;

@Repository
public interface NoteRepository extends JpaRepository<Note, Integer> {

	
public List<Note> findByUser(User user);

@Query("SELECT n FROM Note n WHERE n.user.id = :userId")
List<Note> findAllByUserId(@Param("userId") Integer userId);
}
