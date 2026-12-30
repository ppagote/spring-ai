package com.pranav.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class GenAiChatService {

    private final ChatClient chatClient;

    public GenAiChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String chatWithGenAi(String userInput) {
        return chatClient
                .prompt(userInput)
                .call()
                .content();
    }
}
