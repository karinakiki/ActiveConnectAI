package com.connect.active.service.implementation;

import com.connect.active.entities.Event;
import com.connect.active.repo.EventRepository;
import com.connect.active.service.interface_.EventService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EventServiceImpl implements EventService {
    @Autowired
    EventRepository repo;

    @Override
    public Event getEventByName(String eventName) {
        return repo.getEventByEventName(eventName).orElseThrow(()-> new EntityNotFoundException("No event found: "+eventName));
    }

    @Override
    public void saveEvent(Event event) {
        repo.save(event);
    }
}
