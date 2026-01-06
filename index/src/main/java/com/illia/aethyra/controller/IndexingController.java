package com.illia.aethyra.controller;


import com.illia.aethyra.model.dto.IndexRequest;
import com.illia.aethyra.service.IngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/index")
@RequiredArgsConstructor
@CrossOrigin("*")
public class IndexingController {

    private final IngestionService ingestionService;

    @PostMapping("")
    public ResponseEntity<Map<String, Object>> indexFromUrl(@RequestBody IndexRequest request) {
        var chunks = ingestionService.index(request.sourceType(), request.source());
        return ResponseEntity.ok(Map.of(
                "message", "Indexing completed successfully",
                "chunks", chunks
        ));
    }

}

