package com.catchup.platform.news.domain.model.queries;

/**
 * @summary
 * This class represents the query to get a favorite news source by News API key and source ID
 * @param newsApikey - The News API key used to identify the user
 * @param sourceId - The source ID of the favorite news source
 */
public record GetFavoriteSourceByNewsApiKeyAndSourceIdQuery(String newsApikey, String sourceId) {
    public GetFavoriteSourceByNewsApiKeyAndSourceIdQuery {
        if (newsApikey == null || newsApikey.isBlank()) {
            throw new IllegalArgumentException("newsApikey cannot be null or blank");
        }
        if (sourceId == null || sourceId.isBlank()) {
            throw new IllegalArgumentException("sourceId cannot be null or blank");
        }
    }
}
