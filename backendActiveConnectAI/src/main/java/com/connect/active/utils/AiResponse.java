package com.connect.active.utils;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
public class AiResponse {
    @JsonProperty String comment;
    @JsonProperty Event event;
}
