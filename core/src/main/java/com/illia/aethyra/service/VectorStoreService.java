package com.illia.aethyra.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VectorStoreService {

    private final VectorStore vectorStore;

    public List<Document> similaritySearch(String question) {
        var documents = vectorStore.similaritySearch(
                SearchRequest.builder().query(question)
                        .topK(5)
                        .build());
        System.out.println("Found: " + documents.size() + " documents");
        return documents.stream()
                .filter(d -> (Float) d.getMetadata().get("distance") < 1.2)
                .collect(Collectors.toList());
    }
}