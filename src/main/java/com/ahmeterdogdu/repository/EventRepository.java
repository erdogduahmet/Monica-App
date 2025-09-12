package com.ahmeterdogdu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ahmeterdogdu.entities.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {

	@Query("SELECT DISTINCT e FROM Event e LEFT JOIN FETCH e.users")
    List<Event> findAllWithRelations();

    @Query("SELECT e FROM Event e LEFT JOIN FETCH e.users WHERE e.id = :id")
    Optional<Event> findByIdWithRelations(@Param("id") Integer id);
}
