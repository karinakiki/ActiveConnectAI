package com.connect.active.service.interface_;

import com.connect.active.entities.ChatMessage;

import java.time.Instant;

public interface ChatMessageService_ {
    void savePrivate(String sender, String recipient, String content, Instant sentAt);
    void saveGroup(String senderEmail, Long groupId, String content, Instant sentAt);
    ChatMessage create(String senderEmail, String content, Instant sentAt);
}
