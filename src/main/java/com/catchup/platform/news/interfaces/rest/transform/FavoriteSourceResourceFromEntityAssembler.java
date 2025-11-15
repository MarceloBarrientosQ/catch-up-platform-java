package com.catchup.platform.news.interfaces.rest.transform;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import com.catchup.platform.news.interfaces.rest.resources.FavoriteSourceResource;

/**
 * Assembler to convert FavoriteSource entity to FavoriteSourceResource.
 */
public class FavoriteSourceResourceFromEntityAssembler {

    public static FavoriteSourceResource toResourceFromEntity(FavoriteSource entity) {
        return new FavoriteSourceResource(entity.getId(), entity.getNewsApikey(), entity.getSourceId());
    }
}
