package com.albertmartorell.tvmaze.data.network

import com.albertmartorell.tvmaze.data.network.model.SearchShowResultDto
import com.albertmartorell.tvmaze.data.network.model.ShowDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit endpoint contract for public TVMaze show search and detail lookups.
 */
internal interface TvMazeApi {

    @GET("search/shows")
    suspend fun searchShows(@Query("q") query: String): List<SearchShowResultDto>

    @GET("shows/{id}")
    suspend fun getShowById(@Path("id") showId: Int): ShowDto
}
