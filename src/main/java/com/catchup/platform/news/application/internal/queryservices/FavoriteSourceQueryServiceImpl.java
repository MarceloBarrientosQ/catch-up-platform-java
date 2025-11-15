package com.catchup.platform.news.application.internal.queryservices;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import com.catchup.platform.news.domain.model.queries.GetAllFavoriteSourceByNewsApiKeyQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByIdQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByNewsApiKeyAndSourceIdQuery;
import com.catchup.platform.news.domain.services.FavoriteSourceQueryService;
import com.catchup.platform.news.infrastructure.persistence.jpa.FavoriteSourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of FavoriteSourceQueryService for handling favorite source queries.
 */
@Service
public class FavoriteSourceQueryServiceImpl implements FavoriteSourceQueryService {

    private final FavoriteSourceRepository favoriteSourceRepository;

    public FavoriteSourceQueryServiceImpl(FavoriteSourceRepository favoriteSourceRepository) {
        this.favoriteSourceRepository = favoriteSourceRepository;
    }


    @Override
    public List<FavoriteSource> handle(GetAllFavoriteSourceByNewsApiKeyQuery query) {
        return favoriteSourceRepository.findAllByNewsApikey(query.newsApikey());
    }

    @Override
    public Optional<FavoriteSource> handle(GetFavoriteSourceByIdQuery query) {
        return favoriteSourceRepository.findById(query.id());
    }

    @Override
    public Optional<FavoriteSource> handle(GetFavoriteSourceByNewsApiKeyAndSourceIdQuery query) {
        return favoriteSourceRepository.findByNewsApikeyAndSourceId(query.newsApikey(), query.sourceId());
    }
}
