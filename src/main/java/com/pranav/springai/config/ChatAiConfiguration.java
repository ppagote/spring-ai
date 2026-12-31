package com.pranav.springai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatAiConfiguration {

    @Bean
    public ChatClient genAiClientBuilder(GoogleGenAiChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }

    @Bean
    public ChatClient openAiClientBuilder(OpenAiChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}
