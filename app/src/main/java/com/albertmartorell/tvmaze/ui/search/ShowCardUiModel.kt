package com.albertmartorell.tvmaze.ui.search

/**
 * Display-ready show card model with non-nullable, default-free fields.
 * Empty strings denote optional attributes omitted by TVMaze.
 */
data class ShowCardUiModel(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val ratingLabel: String,
    val subtitle: String,
)
