package com.connect.active.service.implementation;
import com.connect.active.service.interface_.OllamaServiceInterface;
import com.connect.active.utils.AiResponse;
import com.connect.active.utils.SpringAiTools;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import java.time.ZoneId;
import static com.connect.active.utils.SystemPrompt.SYSTEM_PROMPT;


@Service
public class OllamaServiceImpl implements OllamaServiceInterface {
    private static final ZoneId ZONE= ZoneId.of("Europe/Bucharest");
    private final ChatClient chatClient;
    private final SpringAiTools springAiTools;
    public OllamaServiceImpl(ChatClient.Builder builder, SessionService sessionService, SpringAiTools springAiTools) {
       this.chatClient = builder
//        .defaultAdvisors(SessionAdvisors.builder(sessionService)
//                        .compaction
//                        (new TurnCountTrigger(20), WindowCompactionStrategy.builder()
//                        .lastTurns(10).build())
//                        .build())
                        .build();
        this.springAiTools = springAiTools;
    }
    private AiResponse callModel(String message, String conversationId) {
        return chatClient.prompt()
                .tools(springAiTools)
//                .advisors(SessionAdvisors.session(conversationId))
                .system(SYSTEM_PROMPT)
                .user(message)
                .call()
                .entity(AiResponse.class);
    }
    @Override
    public String createEventJsonType(String prompt) {
        String conversationId = "0002";
        String result = callModel(prompt, conversationId).getComment();
        assert result!=null;
        return result;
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

    @Override
    public String searchDataMessagePrompt(String prompt) {
        switch (prompt)
        {
            case "date":
                getTheDate();
            case "wheater":
                getTheWheater();
        }
        return "";
    }

    private void getTheWheater() {
        
    }

    private void getTheDate() {
        
    }
}