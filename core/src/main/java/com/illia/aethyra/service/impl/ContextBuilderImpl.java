package com.illia.aethyra.service.impl;

import com.illia.aethyra.service.ContextBuilder;
import com.illia.aethyra.service.VectorStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContextBuilderImpl implements ContextBuilder {

    private final VectorStoreService vectorStoreService;

    @Override
    public String buildContext(String question) {
        var documents = vectorStoreService.similaritySearch(question);

        return documents.stream()
                .map(Document::getFormattedContent)
                .collect(Collectors.joining("\n\n"));
    }
}
