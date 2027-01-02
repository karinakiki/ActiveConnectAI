package com.connect.active.controller;

import com.connect.active.entities.ChatMessageResponse;
import com.connect.active.service.interface_.ChatMessageService_;
import com.connect.active.service.interface_.GroupService_;
import com.connect.active.utils.ChatMessageRequest;
import com.connect.active.enums.MessageType;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;

import java.nio.file.AccessDeniedException;
import java.time.Instant;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;
    @Autowired
    GroupService_ groupService;
    @Autowired
    ChatMessageService_ chatMessageService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Validated @Payload ChatMessageRequest request,
                            Authentication authentication) throws AccessDeniedException {
        if(!authentication.isAuthenticated())
            return;
        String sender = authentication.getName();
        var message = new ChatMessageResponse(
                request.content(),
                sender,
                request.target(),
                request.targetId(),
                MessageType.CHAT,
                Instant.now()
        );
        //to do save to the dbMessages
        switch (request.target())
        {
            case PRIVATE -> {
                //chatMessageService.savePrivate(sender, request.targetId(), request.content(),message.sentAt());
                messagingTemplate.convertAndSendToUser(request.targetId(), "/queue/messages", message);
                messagingTemplate.convertAndSendToUser(sender, "/queue/messages", message);
            }
            case GROUP -> {
                Long groupId = Long.valueOf(request.targetId());
                if(!groupService.isMember(groupId, sender))
                {
                    throw new AccessDeniedException("Not a member of the group");
                }
                //chatMessageService.saveGroup(sender, groupId, request.content(), message.sentAt());
                messagingTemplate.convertAndSend("/topic/groups/"+groupId, message);
            }
        }
    }
//    @MessageMapping("chat.addUser")
//    @SendTo("/topic/public")
//    public ChatMessage addUser(@Payload ChatMessage chatMessage,
//                               SimpMessageHeaderAccessor headerAccessor
//                               )
//    {
//        headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
//        return  chatMessage;
//    }
}
