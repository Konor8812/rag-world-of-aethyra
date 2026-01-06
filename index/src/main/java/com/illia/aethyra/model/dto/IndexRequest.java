package com.illia.aethyra.model.dto;

import com.illia.aethyra.enums.ContentSourceType;

public record IndexRequest(String source, ContentSourceType sourceType) {
}