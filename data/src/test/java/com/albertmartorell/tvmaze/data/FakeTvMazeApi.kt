package com.albertmartorell.tvmaze.data

import com.albertmartorell.tvmaze.data.network.TvMazeApi
import com.albertmartorell.tvmaze.data.network.model.SearchShowResultDto
import com.albertmartorell.tvmaze.data.network.model.ShowDto

internal class FakeTvMazeApi : TvMazeApi {

    var searchCallCount: Int = 0
        private set
    var detailCallCount: Int = 0
        private set
    var lastSearchQuery: String? = null
        private set
    var lastDetailShowId: Int? = null
        private set

    var searchHandler: suspend (String) -> List<SearchShowResultDto> = { emptyList() }
    var detailHandler: suspend (Int) -> ShowDto = { id ->
        error("No fake response configured for show id=$id")
    }

    override suspend fun searchShows(query: String): List<SearchShowResultDto> {
        searchCallCount += 1
        lastSearchQuery = query
        return searchHandler(query)
    }

    override suspend fun getShowById(showId: Int): ShowDto {
        detailCallCount += 1
        lastDetailShowId = showId
        return detailHandler(showId)
    }
}
