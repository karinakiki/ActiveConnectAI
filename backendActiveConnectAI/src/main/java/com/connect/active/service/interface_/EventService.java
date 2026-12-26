package com.connect.active.service.interface_;

import com.connect.active.entities.Event;

public interface EventService {
    Event getEventByName(String eventName);
    void saveEvent(Event event);
}
