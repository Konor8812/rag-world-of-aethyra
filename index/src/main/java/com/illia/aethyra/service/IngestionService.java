package com.illia.aethyra.service;

import com.illia.aethyra.enums.ContentSourceType;

public interface IngestionService {
    int index(ContentSourceType sourceType, String source);
}