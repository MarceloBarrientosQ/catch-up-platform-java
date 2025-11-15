package com.catchup.platform.news.infrastructure.persistence.jpa;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for managing FavoriteSource entities.
 */
@Repository
public interface FavoriteSourceRepository extends JpaRepository<FavoriteSource, Long> {

    /**
     * Find all favorite sources by news API key.
     * @param newsApiKey the news API key
     * @return list of favorite sources
     */
    List<FavoriteSource> findAllByNewsApikey(String newsApiKey);

    /**
     * Check if a favorite source exists by news API key and source ID.
     * @param newsApiKey - the news API key
     * @param sourceId - the source ID
     * @return true if exists, false otherwise
     */
    boolean existsByNewsApikeyAndSourceId(String newsApiKey, String sourceId);

    /**
     * Find a favorite source by news API key and source ID.
     * @param newsApiKey - the news API key
     * @param sourceId - the source ID
     * @return an Optional containing the favorite source if found, or empty if not found
     */
    Optional<FavoriteSource> findByNewsApikeyAndSourceId(String newsApiKey, String sourceId);
}
