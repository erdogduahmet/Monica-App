package com.ahmeterdogdu.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	public Optional<User> findByeMail(String eMail);
	
}
