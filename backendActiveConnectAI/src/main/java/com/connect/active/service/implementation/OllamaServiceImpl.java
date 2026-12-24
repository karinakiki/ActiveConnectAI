package com.connect.active.service.implementation;
import com.connect.active.service.interface_.OllamaServiceInterface;
import jakarta.mail.Message;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.MemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
@Configuration
public class OllamaServiceImpl implements OllamaServiceInterface {

    private final ChatClient chatClient;
    public OllamaServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.defaultAdvisors(MessageChatMemoryAdvisor.builder(MessageWindowChatMemory.builder().maxMessages(10).build()).build()).build();
    }

    @Override
    public String createEventJsonType(String prompt) {
        String conversationId = "0001";
        String content = chatClient.prompt().advisors(a -> a.param(MemoryAdvisor.CONVERSATION_ID, conversationId)).system("Hello, the next file is a " +
                        "json format only response, not other sentence is accepted, use null if some values are missing").user(prompt).call()
                .content();
        return content;
    }

    @Override
    public String sendMessageFromPrompt(String prompt) {
        return "";
    }

    @Override
    public String editEventsFromPrompt(String prompt) {
        return "";
    }

    @Override
    public String sendChatMessagesPrompt(String prompt) {
        return "";
    }
}