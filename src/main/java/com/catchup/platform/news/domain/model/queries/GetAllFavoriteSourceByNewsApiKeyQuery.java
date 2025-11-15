package com.catchup.platform.news.domain.model.queries;

/**
 * @summary
 * This class represents the query to get all favorite news sources by a specific News API key.
 * @param newsApikey The News API key used to filter favorite sources.
 */
public record GetAllFavoriteSourceByNewsApiKeyQuery(String newsApikey) {
    public GetAllFavoriteSourceByNewsApiKeyQuery {
        if (newsApikey == null || newsApikey.isBlank()) {
            throw new IllegalArgumentException("newsApikey cannot be null or blank");
        }
    }
}
