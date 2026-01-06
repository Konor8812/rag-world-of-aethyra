package com.illia.aethyra.pipeline;

import com.illia.aethyra.model.ContentSection;
import com.illia.aethyra.model.TextChunk;
import com.illia.aethyra.service.VectorStoreService;
import com.illia.aethyra.utils.TextChunker;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class IndexingPipeline {

    private final TextChunker textChunker;
    private final VectorStoreService vectorStoreService;

    public int index(List<ContentSection> sections) {
        var chunks = textChunker.chunkText(sections);
        var documents = mapToDocuments(chunks);
        vectorStoreService.addDocuments(documents);
        return documents.size();
    }

    private List<Document> mapToDocuments(List<TextChunk> chunks) {
        return chunks.stream()
                .map(chunk -> new Document(
                        UUID.randomUUID().toString(),
                        chunk.text(),
                        Map.of(
                                "section_title", chunk.sectionTitle(),
                                "chunk_index", chunk.chunkIndex()
                        )
                ))
                .toList();
    }
}