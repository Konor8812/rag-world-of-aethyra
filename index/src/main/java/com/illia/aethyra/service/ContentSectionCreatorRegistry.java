package com.illia.aethyra.service;

import com.illia.aethyra.enums.ContentSourceType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ContentSectionCreatorRegistry {

    private final Map<ContentSourceType, ContentSectionBuilder> builders;

    public ContentSectionCreatorRegistry(List<ContentSectionBuilder> builders) {
        this.builders = builders.stream()
                .collect(Collectors.toUnmodifiableMap(
                        ContentSectionBuilder::getContentSourceType,
                        Function.identity()
                ));
    }

    public ContentSectionBuilder get(ContentSourceType sourceType) {
        var creator = builders.get(sourceType);
        if (creator == null) {
            throw new IllegalArgumentException("No creator for source type: " + sourceType);
        }
        return creator;
    }
}