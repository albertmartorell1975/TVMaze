package com.albertmartorell.tvmaze.ui.search

import com.albertmartorell.tvmaze.domain.model.Show
import org.junit.Assert.assertEquals
import org.junit.Test

class ShowCardUiMapperTest {

    @Test
    fun toCardUiModel_formatsFullAndPartialShowFieldsWithoutNulls() {
        val fullShow = Show(
            id = 169,
            name = "Breaking Bad",
            imageUrl = "https://example.com/breaking-bad.jpg",
            rating = 9.24,
            genres = listOf("Drama", "Crime"),
            status = "Ended",
            premieredYear = "2008",
            summary = "Summary",
        )
        assertEquals(
            ShowCardUiModel(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "https://example.com/breaking-bad.jpg",
                ratingLabel = "9.2",
                subtitle = "Drama · 2008",
            ),
            fullShow.toCardUiModel(),
        )

        val genreOnly = fullShow.copy(imageUrl = null, rating = 8.0, premieredYear = null)
        assertEquals(
            ShowCardUiModel(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "",
                ratingLabel = "8.0",
                subtitle = "Drama",
            ),
            genreOnly.toCardUiModel(),
        )

        val yearOnly = fullShow.copy(genres = emptyList(), rating = null, premieredYear = "2024")
        assertEquals(
            ShowCardUiModel(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "https://example.com/breaking-bad.jpg",
                ratingLabel = "",
                subtitle = "2024",
            ),
            yearOnly.toCardUiModel(),
        )

        val blankFields = fullShow.copy(
            imageUrl = null,
            rating = null,
            genres = listOf("   "),
            premieredYear = "",
        )
        assertEquals(
            ShowCardUiModel(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "",
                ratingLabel = "",
                subtitle = "",
            ),
            blankFields.toCardUiModel(),
        )

        val allNullOptional = fullShow.copy(
            imageUrl = null,
            rating = null,
            genres = emptyList(),
            premieredYear = null,
        )
        assertEquals(
            ShowCardUiModel(
                id = 169,
                name = "Breaking Bad",
                imageUrl = "",
                ratingLabel = "",
                subtitle = "",
            ),
            allNullOptional.toCardUiModel(),
        )
    }
}
