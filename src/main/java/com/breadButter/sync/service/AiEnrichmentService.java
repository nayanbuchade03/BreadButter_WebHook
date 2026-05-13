package com.breadButter.sync.service;

import com.breadButter.sync.dto.EnrichmentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiEnrichmentService {

    private final ChatClient chatClient;

    public AiEnrichmentService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Retryable(retryFor = { Exception.class }, maxAttempts = 3, backoff = @Backoff(delay = 2000))
    public EnrichmentResponse enrichContent(String rawCaption) {
        log.info("Calling AI to enrich content...");

        String prompt = "Act as a creative director. Turn this casual caption into a professional, 3-word portfolio tag and a short title. Format as Tag|Title. Caption: " + rawCaption;

        /*
        String aiResponse = chatClient.prompt()
                .user(prompt)
                .call()
                .content();
         */

        try { Thread.sleep(1000); } catch (InterruptedException e) {}

        String aiResponse = "UI/UX Design | Dark Mode Dashboard";

        String[] parts = aiResponse.split("\\|");
        return new EnrichmentResponse(
                parts.length > 0 ? parts[0].trim() : "Creative",
                parts.length > 1 ? parts[1].trim() : "New Work"
        );
    }

    @Recover
    public EnrichmentResponse recover(Exception e, String rawCaption) {
        log.error("AI Enrichment failed after retries. Falling back to defaults.");
        return new EnrichmentResponse("Imported Work", "Draft Title");
    }
}
