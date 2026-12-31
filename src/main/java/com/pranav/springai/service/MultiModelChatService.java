package com.pranav.springai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MultiModelChatService {

    private final ChatClient genAiChatClient;
    private final ChatClient openAiChatClient;

    public MultiModelChatService(@Qualifier("genAiClientBuilder") ChatClient genAiChatClient,
                                 @Qualifier("openAiClientBuilder") ChatClient openAiChatClient) {
        this.genAiChatClient = genAiChatClient;
        this.openAiChatClient = openAiChatClient;
    }

    public String chatWithGenAi(String userInput) {
        return genAiChatClient
                .prompt(userInput)
                .call()
                .content();
    }

    public String chatWithOpenAi(String userInput) {
        return openAiChatClient
                .prompt(userInput)
                .call()
                .content();
    }
}
