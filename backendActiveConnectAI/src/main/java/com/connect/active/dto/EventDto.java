package com.connect.active.dto;

import com.connect.active.entities.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EventDto {
    private String eventName;
    private String eventDesc;
    private int eventCreatorId;
}
