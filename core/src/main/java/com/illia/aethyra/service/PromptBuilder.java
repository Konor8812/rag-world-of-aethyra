package com.illia.aethyra.service;

import org.springframework.stereotype.Service;

import static com.illia.aethyra.config.constants.PromptConstants.LORE_QUESTION_PROMPT_RAW;

@Service
public class PromptBuilder {

    public String buildLoreQuestionPrompt(String context, String question) {
        return LORE_QUESTION_PROMPT_RAW.formatted(context, question);
    }
}
