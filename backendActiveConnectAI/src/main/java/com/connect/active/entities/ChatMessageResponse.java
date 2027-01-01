package com.connect.active.entities;


import com.connect.active.enums.ChatTarget;
import com.connect.active.enums.MessageType;
import lombok.*;

import java.time.Instant;

@Builder
public record ChatMessageResponse (
    String content,
    String sender,
    ChatTarget sendTo,
    String targetId,
    MessageType type,
    Instant sentAt
)
{}