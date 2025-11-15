package com.catchup.platform.news.interfaces.rest.transform;

import com.catchup.platform.news.domain.model.commands.CreateFavoriteSourceCommand;
import com.catchup.platform.news.interfaces.rest.resources.CreateFavoriteSourceResource;

/**
 * Assembler to convert CreateFavoriteSourceResource to CreateFavoriteSourceCommand.
 */
public class CreateFavoriteSourceCommandFromResourceAssembler {
    public static CreateFavoriteSourceCommand toCommandFromResource(CreateFavoriteSourceResource resource) {
        return new CreateFavoriteSourceCommand(resource.newsApiKey(), resource.sourceId());
    }
}
