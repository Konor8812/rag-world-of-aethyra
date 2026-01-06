package com.illia.aethyra.controller;

import com.illia.aethyra.controller.dto.ChatRequest;
import com.illia.aethyra.controller.dto.ChatResponse;
import com.illia.aethyra.service.LoreChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final LoreChatService chatService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return chatService.respondLoreQuestion(request.question());
    }
}

