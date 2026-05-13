package com.breadButter.sync.dto;

public record SyncRequest(
        String externalId,
        String platform,
        String rawContent,
        String mediaUrl
) {}
