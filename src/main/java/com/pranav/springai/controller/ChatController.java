package com.pranav.springai.controller;

import com.pranav.springai.service.GenAiChatService;
import com.pranav.springai.service.MultiModelChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final GenAiChatService genAiChatService;
    private final MultiModelChatService multiModelChatService;

    public ChatController(GenAiChatService genAiChatService, MultiModelChatService multiModelChatService) {
        this.genAiChatService = genAiChatService;
        this.multiModelChatService = multiModelChatService;
    }

    @PostMapping("/chat")
    public String chatWithGenAi(@RequestBody String prompt) {
        return genAiChatService.chatWithGenAi(prompt);
    }

    @PostMapping("multi-model/chat/genai")
    public String chatWithGenAiModel(@RequestBody String prompt) {
        return multiModelChatService.chatWithGenAi(prompt);
    }

    @PostMapping("multi-model/chat/openai")
    public String chatWithOpenAiModel(@RequestBody String prompt) {
        return multiModelChatService.chatWithOpenAi(prompt);
    }

}
