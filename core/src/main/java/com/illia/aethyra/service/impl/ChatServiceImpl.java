package com.illia.aethyra.service.impl;

import com.illia.aethyra.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Override
    public String callModel(String prompt) {
        return chatClient.prompt(prompt).call().content();
    }
}
