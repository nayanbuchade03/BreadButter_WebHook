package com.breadButter.sync.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class PortfolioItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String externalId;

    private String sourcePlatform;
    private String externalUrl;

    @Column(length = 1000)
    private String originalCaption;

    private String aiGeneratedTag;
    private String optimizedTitle;
    private LocalDateTime syncedAt;
}