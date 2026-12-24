package com.connect.active.service.interface_;

public interface OllamaServiceInterface {
    String createEventJsonType(String prompt);
    String sendMessageFromPrompt(String prompt);
    String editEventsFromPrompt(String prompt);
    String sendChatMessagesPrompt(String prompt);
    String searchDataMessagePrompt(String prompt);
}
