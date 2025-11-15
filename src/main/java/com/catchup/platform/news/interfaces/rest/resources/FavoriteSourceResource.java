package com.catchup.platform.news.interfaces.rest.resources;

/**
 * Resource record for FavoriteSource.
 */
public record FavoriteSourceResource(Long id, String newsApiKey, String sourceId) {
}
