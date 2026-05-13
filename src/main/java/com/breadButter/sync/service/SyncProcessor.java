package com.breadButter.sync.service;

import com.breadButter.sync.domain.PortfolioItem;
import com.breadButter.sync.dto.SyncRequest;
import com.breadButter.sync.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class SyncProcessor {

    private final AiEnrichmentService aiService;
    private final PortfolioRepository repository;

    @Transactional
    public void process(SyncRequest request) {
        log.info("Processing sync for {} post: {}", request.platform(), request.externalId());

        PortfolioItem item = repository.findByExternalId(request.externalId()).orElse(new PortfolioItem());

        if (item.getId() != null) {
            log.info("Post {} already exists. Updating the post.", request.externalId());
        }

        var enrichedData = aiService.enrichContent(request.rawContent());

        item.setExternalId(request.externalId());
        item.setSourcePlatform(request.platform());
        item.setExternalUrl(request.mediaUrl());
        item.setOriginalCaption(request.rawContent());
        item.setAiGeneratedTag(enrichedData.tag());
        item.setOptimizedTitle(enrichedData.title());
        item.setSyncedAt(LocalDateTime.now());

        repository.save(item);
        log.info("Successfully synced portfolio item. Tag applied: {}", item.getAiGeneratedTag());
    }
}
