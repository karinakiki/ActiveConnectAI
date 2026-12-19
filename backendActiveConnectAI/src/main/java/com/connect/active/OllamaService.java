package com.connect.active;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

@Configuration
public class OllamaService {
    Scanner scanner = new Scanner(System.in);
    @Bean
    public CommandLineRunner runner(ChatClient.Builder chatClintBuilder)
    {
        System.out.println("Chat client is instantiated");
        return args -> {
            for(;;)
            {
                var chatClient = chatClintBuilder.build();
                var response = chatClient.prompt()
                        .system("your next answer will be in json format by selecting key" +
                                "words from the users input, it will create an event, so you take the location, time" +
                                "number of participants, and the city, after that explain what is the event id and why is not like an id from a database")
                        .user(scanner.nextLine())
                        .call()
                        .content();
                System.out.println(response);
            }
        };
    }
}