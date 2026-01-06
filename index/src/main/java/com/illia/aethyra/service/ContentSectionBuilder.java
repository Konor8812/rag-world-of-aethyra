package com.illia.aethyra.service;

import com.illia.aethyra.enums.ContentSourceType;
import com.illia.aethyra.model.ContentSection;

import java.util.List;

public interface ContentSectionBuilder {

    ContentSourceType getContentSourceType();

    List<ContentSection> createSections(String source);
}
