package com.albertmartorell.tvmaze.domain.model

/**
 * Pure domain representation of a TV show.
 * Nullable fields represent attributes that TVMaze genuinely omits for some titles.
 */
data class Show(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val rating: Double?,
    val genres: List<String>,
    val status: String?,
    val premieredYear: String?,
    val summary: String?,
)
