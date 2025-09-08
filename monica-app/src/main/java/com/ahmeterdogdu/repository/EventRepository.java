package com.ahmeterdogdu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {

}
