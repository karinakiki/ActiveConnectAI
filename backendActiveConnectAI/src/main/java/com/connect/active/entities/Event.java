package com.connect.active.entities;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "events")
@ToString
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;
    private String eventName;
    private String description;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    private User createdBy;
    private String date;
    private String location;
    private int nr_people;

    public Event(String eventName, String description, User user, String date, String location, int nrOfPeople) {
        this.eventName = eventName;
        this.description = description;
        this.createdBy = user;
        this.date = date;
        this.location = location;
        this.nr_people = nrOfPeople;
    }
}
