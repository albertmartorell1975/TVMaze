package com.albertmartorell.tvmaze.data.network.model

import kotlinx.serialization.Serializable

@Serializable
internal data class SearchShowResultDto(
    val show: ShowDto,
)

@Serializable
internal data class ShowDto(
    val id: Int,
    val name: String,
    val image: ShowImageDto?,
    val rating: ShowRatingDto?,
    val genres: List<String>?,
    val status: String?,
    val premiered: String?,
    val summary: String?,
)

@Serializable
internal data class ShowImageDto(
    val medium: String?,
    val original: String?,
)

@Serializable
internal data class ShowRatingDto(
    val average: Double?,
)
