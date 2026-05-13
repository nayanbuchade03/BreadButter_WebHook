package com.breadButter.sync.controller;

import com.breadButter.sync.dto.SyncRequest;
import com.breadButter.sync.service.SyncProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/sync")
@RequiredArgsConstructor
@Slf4j
public class WebhookController {

    private final SyncProcessor syncProcessor;

    @PostMapping("/instagram")
    public ResponseEntity<String> handleInstagramWebhook(@RequestBody Map<String, Object> payload) {
        log.info("Received Instagram Webhook Payload");

        try {
            String externalId = (String) payload.getOrDefault("id", "ig_" + System.currentTimeMillis());
            String rawCaption = (String) payload.getOrDefault("caption", "");
            String mediaUrl = (String) payload.getOrDefault("media_url", "");

            SyncRequest request = new SyncRequest(externalId, "Instagram", rawCaption, mediaUrl);

            syncProcessor.process(request);

            return ResponseEntity.ok("Webhook successfully received and processed.");

        } catch (Exception e) {
            log.error("Failed to process webhook: {}", e.getMessage());
            return ResponseEntity.internalServerError().body("Processing failed.");
        }
    }
}
