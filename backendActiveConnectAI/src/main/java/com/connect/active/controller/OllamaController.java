package com.connect.active.controller;

import com.connect.active.entities.User;
import com.connect.active.service.implementation.OllamaServiceImpl;
import com.connect.active.service.interface_.OllamaServiceInterface;
import com.connect.active.service.interface_.UserService;
import org.jspecify.annotations.NonNull;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/public/api/ollama")
public class OllamaController {

    @Autowired
    @Qualifier("ollamaServiceImpl")
    OllamaServiceInterface ollamaService;
    @Autowired
    UserService userService;

    @PostMapping("/eventCreateRequest")
    private String createRequestEvent(@RequestBody @NonNull PromptRequest request) {
        System.out.println("Hello from prompt");
        User user = userService.getUserData("Nicu");
        System.out.println("The users name is "+user.getName());
        return ollamaService.createEventJsonType(request.prompt());

    }
    @PostMapping("/ask-ai")
    private String chatOllamaApi(@RequestBody @NonNull PromptRequest request)
    {
        System.out.println("Asking the ai");
        return ollamaService.sendChatMessagesPrompt(request.prompt());
    }
}
record PromptRequest(String prompt)
{

}