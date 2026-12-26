package com.connect.active.repo;

import com.connect.active.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Optional;


@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {
    Optional<Event> getEventByEventName(String eventName);
}
