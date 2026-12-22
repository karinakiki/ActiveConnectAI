package com.connect.active.service.implementation;
import com.connect.active.service.interface_.OllamaServiceInterface;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
@Service
@Configuration
public class OllamaServiceImpl implements OllamaServiceInterface {

    private final ChatClient chatClient;
    public OllamaServiceImpl(ChatClient.Builder builder, SessionService sessionService ) {
        this.chatClient = builder.defaultAdvisors(SessionAdvisors.builder(sessionService)
                        .compaction
                        (new TurnCountTrigger(20), WindowCompactionStrategy.builder()
                        .lastTurns(10).build())
                        .build())
                        .build();
    }

    @Override
    public String createEventJsonType(String prompt) {
        String conversationId = "0001";
        String content = chatClient.prompt()
                        .advisors(SessionAdvisors.session(conversationId))
                        .system("""
                You are the assistant of an events app.

                returned_comment: your reply to the user's latest message, in your own words.
                returned_value: the event details, only if the latest message creates or changes an event. Otherwise null.

                Rules:
                - Reply in the language of the latest message, even if earlier replies used another one.
                - If the user asks for a specific language, use it.
                - If the language is unclear and the city is in Romania, reply in Romanian.
                - Never repeat an old event when the user is only asking a question.
                - Use null for missing event details. Do not invent them.

                Example:
                User: de ce nu imi raspunzi in romana?
                {"returned_comment": "Ai dreptate, îmi cer scuze! De acum îți răspund în română.", "returned_value": null}
                """).user(prompt).call()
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