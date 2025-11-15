package com.catchup.platform.news.domain.model.queries;

/**
 * @summary
 * This class represents the query to get a favorite news source by its unique identifier.
 * @param id - the unique identifier of the favorite news source.
 */
public record GetFavoriteSourceByIdQuery(Long id) {
    public GetFavoriteSourceByIdQuery {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("id must be a positive number");
        }
    }
}
