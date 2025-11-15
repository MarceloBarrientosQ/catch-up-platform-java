package com.catchup.platform.news.application.internal.commandservices;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import com.catchup.platform.news.domain.model.commands.CreateFavoriteSourceCommand;
import com.catchup.platform.news.domain.services.FavoriteSourceCommandService;
import com.catchup.platform.news.infrastructure.persistence.jpa.FavoriteSourceRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of FavoriteSourceCommandService for handling favorite source commands.
 */
@Service
public class FavoriteSourceCommandServiceImpl implements FavoriteSourceCommandService {

    private final FavoriteSourceRepository favoriteSourceRepository;

    public FavoriteSourceCommandServiceImpl(FavoriteSourceRepository favoriteSourceRepository) {
        this.favoriteSourceRepository = favoriteSourceRepository;
    }

    @Override
    public Optional<FavoriteSource> handle(CreateFavoriteSourceCommand command) {
        if (favoriteSourceRepository.existsByNewsApikeyAndSourceId(command.newsApikey(),
                command.sourceId())) {
         throw new IllegalArgumentException("News API key already exists for source " + command.sourceId());
        }
        var favoriteSource = new FavoriteSource(command);
        var createdFavoriteSource = favoriteSourceRepository.save(favoriteSource);
        return Optional.of(createdFavoriteSource);

    }
}
