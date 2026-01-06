package com.illia.aethyra.service.impl;

import com.illia.aethyra.enums.ContentSourceType;
import com.illia.aethyra.pipeline.IndexingPipeline;
import com.illia.aethyra.service.ContentSectionCreatorRegistry;
import com.illia.aethyra.service.IngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IngestionServiceImpl implements IngestionService {

    private final IndexingPipeline indexingPipeline;
    private final ContentSectionCreatorRegistry registry;

    public int index(ContentSourceType sourceType, String source) {
        var sections = registry.get(sourceType).createSections(source);
        return indexingPipeline.index(sections);
    }
}