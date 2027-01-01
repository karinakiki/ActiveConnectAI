package com.connect.active.utils;

import com.connect.active.enums.ChatTarget;
import org.springframework.messaging.handler.annotation.Payload;

public record ChatMessageRequest(
        @Payload String content,
        @Payload ChatTarget target,
        @Payload String targetId
) {
}
