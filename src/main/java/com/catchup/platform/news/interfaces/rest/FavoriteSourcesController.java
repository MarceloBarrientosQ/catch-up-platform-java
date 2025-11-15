package com.catchup.platform.news.interfaces.rest;

import com.catchup.platform.news.domain.model.aggregates.FavoriteSource;
import com.catchup.platform.news.domain.model.queries.GetAllFavoriteSourceByNewsApiKeyQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByIdQuery;
import com.catchup.platform.news.domain.model.queries.GetFavoriteSourceByNewsApiKeyAndSourceIdQuery;
import com.catchup.platform.news.domain.services.FavoriteSourceCommandService;
import com.catchup.platform.news.domain.services.FavoriteSourceQueryService;
import com.catchup.platform.news.interfaces.rest.resources.CreateFavoriteSourceResource;
import com.catchup.platform.news.interfaces.rest.resources.FavoriteSourceResource;
import com.catchup.platform.news.interfaces.rest.transform.CreateFavoriteSourceCommandFromResourceAssembler;
import com.catchup.platform.news.interfaces.rest.transform.FavoriteSourceResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/favorite-sources", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Favorite Sources", description = "APIs for managing favorite news sources")
public class FavoriteSourcesController {

    private final FavoriteSourceCommandService favoriteSourceCommandService;
    private final FavoriteSourceQueryService favoriteSourceQueryService;

    /**
     * Constructor for FavoriteSourcesController.
     *
     * @param favoriteSourceCommandService - the command service for favorite sources
     * @param favoriteSourceQueryService   - the query service for favorite sources
     */
    public FavoriteSourcesController(FavoriteSourceCommandService favoriteSourceCommandService,
                                     FavoriteSourceQueryService favoriteSourceQueryService) {
        this.favoriteSourceCommandService = favoriteSourceCommandService;
        this.favoriteSourceQueryService = favoriteSourceQueryService;
    }

    /**
     * Create a new favorite source.
     *
     * @param resource - CreateFavoriteSourceResource containing news API Key and source ID
     * @return ResponseEntity with the created FavoriteSourceResource
     */
    @Operation(summary = "Create a new favorite source",
            description = "Creates a new favorite news source with the provided news API Key and soruce ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Favorite source created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request")
    })
    @PostMapping
    public ResponseEntity<FavoriteSourceResource> createFavoriteSource(@RequestBody CreateFavoriteSourceResource resource) {
        Optional<FavoriteSource> favoriteSource = favoriteSourceCommandService
                .handle(CreateFavoriteSourceCommandFromResourceAssembler.toCommandFromResource(resource));
        return favoriteSource.map(
                        source -> new ResponseEntity<>(
                                FavoriteSourceResourceFromEntityAssembler.toResourceFromEntity(source), CREATED))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @Operation(summary = "Gets a favorite source",
            description = "Gets a favorite source with the provided ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Favorite source found successfully"),
            @ApiResponse(responseCode = "404", description = "Favorite source not found")
    })
    @GetMapping("{id}")
    public ResponseEntity<FavoriteSourceResource> getFavoriteSourceById(@PathVariable Long id) {
        Optional<FavoriteSource> favoriteSource = favoriteSourceQueryService.handle(new GetFavoriteSourceByIdQuery(id));
        return favoriteSource.map(source ->
                        ResponseEntity.ok(FavoriteSourceResourceFromEntityAssembler.toResourceFromEntity(source)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Get all favorite sources by news API key.
     */
    private ResponseEntity<List<FavoriteSourceResource>> getAllFavoriteSourcesByNewsApiKey(String newsApiKey) {
        var getAllFavoriteSourcesByNewsApiKeyQuery = new GetAllFavoriteSourceByNewsApiKeyQuery(newsApiKey);
        var favoriteSources = favoriteSourceQueryService.handle(getAllFavoriteSourcesByNewsApiKeyQuery);
        if (favoriteSources.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        var favoriteSourceResources = favoriteSources.stream()
                .map(FavoriteSourceResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(favoriteSourceResources);
    }

    /**
     * Get favorite source by news API key and source ID.
     */
    private ResponseEntity<FavoriteSourceResource> getFavoriteSourceByNewsApiKeyAndSourceId(String newsApiKey, String sourceId) {
        var getFavoriteSourceByNewsApiKeyAndSourceIdQuery = new GetFavoriteSourceByNewsApiKeyAndSourceIdQuery(newsApiKey, sourceId);
        var favoriteSource = favoriteSourceQueryService.handle(getFavoriteSourceByNewsApiKeyAndSourceIdQuery);
        if (favoriteSource.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return favoriteSource.map(source -> ResponseEntity.ok(
                        FavoriteSourceResourceFromEntityAssembler.toResourceFromEntity(source)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Get favorite sources with parameters",
            description = "Get favorite sources based on provided query parameters. "
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Favorite source(s) found successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request"),
            @ApiResponse(responseCode = "404", description = "Favorite source(s) not found")
    })
    @Parameters({
            @Parameter(name = "newsApiKey", description = "The news API key associated with the favorite sources", required = true),
            @Parameter(name = "sourceId", description = "The source ID of the favorite source", required = false)
    })
    @GetMapping
    public ResponseEntity<?> getFavoriteSourcesWithParameters(@Parameter(name = "params", hidden = true)
                                                              @RequestParam Map<String, String> params) {
        if (params.containsKey("newsApiKey") && params.containsKey("sourceId")) {
            return getFavoriteSourceByNewsApiKeyAndSourceId(params.get("newsApiKey"), params.get("sourceId"));
        } else if (params.containsKey("newsApiKey")) {
            return getAllFavoriteSourcesByNewsApiKey(params.get("newsApiKey"));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}