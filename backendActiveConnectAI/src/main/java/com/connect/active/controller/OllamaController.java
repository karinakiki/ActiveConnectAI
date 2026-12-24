package com.connect.active.controller;

import com.connect.active.service.implementation.OllamaServiceImpl;
import com.connect.active.service.interface_.OllamaServiceInterface;
import org.jspecify.annotations.NonNull;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
@RequestMapping("/public/api/ollama")
public class OllamaController {

    @Autowired
    @Qualifier("ollamaServiceImpl")
    OllamaServiceInterface ollamaService;
    @PostMapping("/eventCreateRequest")
    private String createRequestEvent(@RequestBody @NonNull PromptRequest request) {
        System.out.println("Hello from prompt");
        return ollamaService.createEventJsonType(request.prompt());

    }
}
record PromptRequest(String prompt)
{

}