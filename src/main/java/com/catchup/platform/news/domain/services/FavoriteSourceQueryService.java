package com.catchup.platform.news.domain.services;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import com.catchup.platform.news.domain.model.queries.GetAllFavoriteSourceByNewsApiKeyQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByIdQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByNewsApiKeyAndSourceIdQuery;

import java.util.List;
import java.util.Optional;

public interface FavoriteSourceQueryService {
    List<FavoriteSource> handle(GetAllFavoriteSourceByNewsApiKeyQuery query);

    Optional<FavoriteSource> handle(GetFavoriteSourceByIdQuery query);

    Optional<FavoriteSource> handle(GetFavoriteSourceByNewsApiKeyAndSourceIdQuery query);

}
