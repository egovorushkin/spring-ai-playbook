package dev.egovorushkin.spring_ai_playbook.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String generate(String prompt) {
        return chatClient.prompt()
                .system("You are Senior Java Engineer")
                .user(prompt)
                .call()
                .content();
    }

}
