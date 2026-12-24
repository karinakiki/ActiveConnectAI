package com.connect.active.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Event{
    private String name;
    private String date;
    private String location;
    private String nr_people;
}
