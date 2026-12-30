package com.albertmartorell.tvmaze.data.mapper

import com.albertmartorell.tvmaze.data.network.model.ShowDto
import com.albertmartorell.tvmaze.data.network.model.ShowImageDto
import com.albertmartorell.tvmaze.data.network.model.ShowRatingDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ShowMapperTest {

    @Test
    fun toDomain_stripsHtmlTagsDecodesEntitiesAndExtractsYear() {
        val dto = ShowDto(
            id = 169,
            name = "  Breaking Bad  ",
            image = ShowImageDto(
                medium = "https://img.example/med.jpg",
                original = "https://img.example/orig.jpg",
            ),
            rating = ShowRatingDto(average = 9.5),
            genres = listOf("Drama", "  Crime ", " "),
            status = " Ended ",
            premiered = "2008-01-20",
            summary = "<p><b>Walt</b> &amp; Jesse&#39;s story &#x41;&#X41;.</p><p>Line 1<br/>Line 2 &amp;lt;tag&amp;gt;</p>",
        )

        val show = dto.toDomain()

        assertEquals(169, show.id)
        assertEquals("Breaking Bad", show.name)
        assertEquals("https://img.example/orig.jpg", show.imageUrl)
        assertEquals(9.5, show.rating)
        assertEquals(listOf("Drama", "Crime"), show.genres)
        assertEquals("Ended", show.status)
        assertEquals("2008", show.premieredYear)
        assertEquals("Walt & Jesse's story AA.\n\nLine 1\nLine 2 &lt;tag&gt;", show.summary)
    }

    @Test
    fun toDomain_handlesNullAndBlankOptionalFieldsSafely() {
        val fallbackDto = ShowDto(
            id = 1,
            name = "Fallback",
            image = ShowImageDto(
                medium = "https://img.example/medium-only.jpg",
                original = "   ",
            ),
            rating = ShowRatingDto(average = null),
            genres = null,
            status = "  ",
            premiered = "invalid-date",
            summary = "<p>&nbsp;  <br/></p>",
        )
        val minimalDto = ShowDto(
            id = 2,
            name = "Minimal",
            image = null,
            rating = null,
            genres = null,
            status = null,
            premiered = null,
            summary = null,
        )

        val fallback = fallbackDto.toDomain()
        assertEquals("https://img.example/medium-only.jpg", fallback.imageUrl)
        assertNull(fallback.rating)
        assertEquals(emptyList<String>(), fallback.genres)
        assertNull(fallback.status)
        assertNull(fallback.premieredYear)
        assertNull(fallback.summary)

        val minimal = minimalDto.toDomain()
        assertNull(minimal.imageUrl)
        assertNull(minimal.rating)
        assertEquals(emptyList<String>(), minimal.genres)
        assertNull(minimal.status)
        assertNull(minimal.premieredYear)
        assertNull(minimal.summary)
    }
}
