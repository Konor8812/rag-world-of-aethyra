package com.illia.aethyra.utils;

import com.illia.aethyra.model.ContentSection;
import com.illia.aethyra.model.TextChunk;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TextChunker {

    private static final int CHUNK_SIZE = 800;
    private static final int CHUNK_OVERLAP = 200;

    public List<TextChunk> chunkText(List<ContentSection> sections) {
        List<TextChunk> chunks = new ArrayList<>();

        for (ContentSection section : sections) {
            String content = section.content();
            String sectionTitle = section.title();

            if (content == null || content.isBlank()) {
                continue;
            }

            // Short input → single chunk
            if (content.length() <= CHUNK_SIZE) {
                chunks.add(new TextChunk(
                        content.trim(),
                        sectionTitle,
                        0
                ));
                continue;
            }

            int start = 0;
            int chunkIndex = 0;

            while (start < content.length()) {
                if (chunkIndex > 100_000) {
                    throw new IllegalStateException("Chunking runaway detected");
                }
                int end = Math.min(start + CHUNK_SIZE, content.length());

                // Prefer sentence / word boundary
                if (end < content.length()) {
                    int safeBoundary = start + CHUNK_SIZE / 2;

                    int lastPeriod = content.lastIndexOf('.', end);
                    if (lastPeriod >= safeBoundary) {
                        end = lastPeriod + 1;
                    } else {
                        int lastSpace = content.lastIndexOf(' ', end);
                        if (lastSpace >= safeBoundary) {
                            end = lastSpace;
                        }
                    }
                }

                if (end <= start) {
                    // Absolute safety guard
                    end = Math.min(start + CHUNK_SIZE, content.length());
                }

                String chunkText = content.substring(start, end).trim();

                if (!chunkText.isEmpty()) {
                    chunks.add(new TextChunk(
                            chunkText,
                            sectionTitle,
                            chunkIndex++
                    ));
                }

                // Move forward — GUARANTEED progress
                if (end == content.length()) {
                    break;
                }

                start = Math.max(end - CHUNK_OVERLAP, start + 1);
            }
        }

        return chunks;
    }
}