package com.breadButter.sync.repository;

import com.breadButter.sync.domain.PortfolioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PortfolioRepository extends JpaRepository<PortfolioItem, Long> {
    Optional<PortfolioItem> findByExternalId(String externalId);
}
