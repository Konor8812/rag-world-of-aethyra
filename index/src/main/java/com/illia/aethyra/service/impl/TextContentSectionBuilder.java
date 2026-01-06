package com.illia.aethyra.service.impl;

import com.illia.aethyra.enums.ContentSourceType;
import com.illia.aethyra.model.ContentSection;
import com.illia.aethyra.service.ContentSectionBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TextContentSectionBuilder implements ContentSectionBuilder {

    @Override
    public ContentSourceType getContentSourceType() {
        return ContentSourceType.TEXT;
    }

    @Override
    public List<ContentSection> createSections(String source) {
        return List.of(new ContentSection("Text", source));
    }
}
