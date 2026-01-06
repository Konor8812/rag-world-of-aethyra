package com.illia.aethyra.service.impl;

import com.illia.aethyra.enums.ContentSourceType;
import com.illia.aethyra.model.ContentSection;
import com.illia.aethyra.service.ContentSectionBuilder;
import com.illia.aethyra.utils.HtmlContentExtractor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HtmlContentSectionBuilder implements ContentSectionBuilder {

    private final HtmlContentExtractor htmlContentExtractor;

    @Override
    public ContentSourceType getContentSourceType() {
        return ContentSourceType.HTML;
    }

    @Override
    public List<ContentSection> createSections(String source) {
        return htmlContentExtractor.extract(source);
    }
}
