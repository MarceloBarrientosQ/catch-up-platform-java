package com.catchup.platform.news.domain.model.commands;

/**
 * CreateFavoriteSourceCommand
 * @summary
 * CreateFavoriteSourceCommand is a record class that encapsulates the command
 * to create a favorite news source.
 */
public record CreateFavoriteSourceCommand(String newsApikey, String sourceId) {
    /**
     * Validates the command parameters
     * @throws IllegalArgumentException if any parameter is null or blank
     */
    public CreateFavoriteSourceCommand {
        if (newsApikey == null || newsApikey.isBlank()) {
            throw new IllegalArgumentException("newsApikey cannot be null or blank");
        }
        if (sourceId == null || sourceId.isBlank()) {
            throw new IllegalArgumentException("sourceId cannot be null or blank");
        }
    }
}
