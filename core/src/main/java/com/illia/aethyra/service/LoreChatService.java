package com.illia.aethyra.service;

import com.illia.aethyra.controller.dto.ChatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoreChatService {

    private final ContextBuilder contextBuilder;
    private final PromptBuilder promptBuilder;
    private final ChatService chatService;

    public ChatResponse respondLoreQuestion(String question) {
        var context = contextBuilder.buildContext(question);
        var prompt = promptBuilder.buildLoreQuestionPrompt(context, question);
        var answer = chatService.callModel(prompt);

        return new ChatResponse(answer);
    }
}
