package com.pranav.springai.controller;

import com.pranav.springai.service.GenAiChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final GenAiChatService genAiChatService;

    public ChatController(GenAiChatService genAiChatService) {
        this.genAiChatService = genAiChatService;
    }

    @PostMapping("/chat")
    public String chatWithGenAi(@RequestBody String prompt) {
        return genAiChatService.chatWithGenAi(prompt);
    }

}
