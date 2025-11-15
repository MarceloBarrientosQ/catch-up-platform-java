package com.catchup.platform.news.domain.services;

import com.catchup.platform.news.domain.model.commands.CreateFavoriteSourceCommand;
import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;

import java.util.Optional;

/**
 * @name FavoriteSourceCommandService
 * @summary Service interface for handling
 * commands related to favorite news sources.
 */
public interface FavoriteSourceCommandService {

    /**
     * Handles the creation of a favorite news source.
     * @param command The create favorite source command
     * @return The created FavoriteSource
     * @throws IllegalArgumentException if the command is invalid (newsApikey or
     * sourceId is null or blank)
     */
    Optional<FavoriteSource> handle(CreateFavoriteSourceCommand command);
}
