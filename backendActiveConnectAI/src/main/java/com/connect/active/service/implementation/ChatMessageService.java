package com.connect.active.service.implementation;

import com.connect.active.entities.ChatMessage;
import com.connect.active.repo.ChatMessageRepository;
import com.connect.active.repo.GroupRepository;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.interface_.ChatMessageService_;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ChatMessageService implements ChatMessageService_ {

    @Autowired
    ChatMessageRepository messageRepository;
    @Autowired
    UserRepository userRepository;
    @Autowired
    GroupRepository groupRepository;
    @Override
    public void savePrivate(String sender, String recipient, String content, Instant sentAt) {
        ChatMessage m = create(sender, content, sentAt);
        m.setRecipient(userRepository.findUserByEmail(recipient).orElseThrow());
        messageRepository.save(m);
    }

    @Override
    public void saveGroup(String senderEmail, Long groupId, String content, Instant sentAt) {
        ChatMessage m = create(senderEmail, content, sentAt);
        m.setChatGroup(groupRepository.getReferenceById(groupId));
        messageRepository.save(m);
    }

    @Override
    public ChatMessage create(String senderEmail, String content, Instant sentAt) {
        ChatMessage m = new ChatMessage();
        m.setSender(userRepository.findUserByEmail(senderEmail).orElseThrow());
        m.setContent(content);
        m.setSentAt(sentAt);
        return m;
    }
}
