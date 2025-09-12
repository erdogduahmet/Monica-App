package com.ahmeterdogdu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	public Optional<User> findByeMail(String eMail);
	
	@Query("SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.notes LEFT JOIN FETCH u.events")
    List<User> findAllWithRelations();

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.notes LEFT JOIN FETCH u.events WHERE u.id = :id")
    Optional<User> findByIdWithRelations(@Param("id") Integer id);
	
}
