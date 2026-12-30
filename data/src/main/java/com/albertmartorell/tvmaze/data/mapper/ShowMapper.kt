package com.albertmartorell.tvmaze.data.mapper

import com.albertmartorell.tvmaze.data.network.model.ShowDto
import com.albertmartorell.tvmaze.domain.model.Show

private val PREMIERED_YEAR_REGEX = Regex("""^(\d{4})(?:-\d{2}-\d{2})?$""")
private val PARAGRAPH_BREAK_REGEX = Regex("""</p>\s*<p[^>]*>""", RegexOption.IGNORE_CASE)
private val LINE_BREAK_REGEX = Regex("""<br\s*/?>""", RegexOption.IGNORE_CASE)
private val HTML_TAG_REGEX = Regex("""<[^>]*>""")
private val HTML_ENTITY_REGEX = Regex("""&(#[xX][0-9a-fA-F]+|#[0-9]+|[a-zA-Z]+);""")

internal fun ShowDto.toDomain(): Show = Show(
    id = id,
    name = name.trim(),
    imageUrl = image?.original?.trim()?.takeIf { it.isNotEmpty() }
        ?: image?.medium?.trim()?.takeIf { it.isNotEmpty() },
    rating = rating?.average,
    genres = genres.orEmpty().map(String::trim).filter(String::isNotEmpty),
    status = status?.trim()?.takeIf { it.isNotEmpty() },
    premieredYear = premiered?.trim()?.let { raw ->
        PREMIERED_YEAR_REGEX.matchEntire(raw)?.groupValues?.get(1)
    },
    summary = summary?.let(HtmlSanitizer::sanitize),
)

/**
 * Pure-Kotlin HTML tag stripper and single-pass entity decoder for TVMaze summaries
 * so `:data` tests stay free of Android framework dependencies.
 */
internal object HtmlSanitizer {

    private val namedEntities: Map<String, String> = mapOf(
        "amp" to "&",
        "lt" to "<",
        "gt" to ">",
        "quot" to "\"",
        "apos" to "'",
        "nbsp" to " ",
        "mdash" to "\u2014",
        "ndash" to "\u2013",
    )

    fun sanitize(rawHtml: String): String? {
        val withoutTags = rawHtml
            .replace(PARAGRAPH_BREAK_REGEX, "\n\n")
            .replace(LINE_BREAK_REGEX, "\n")
            .replace(HTML_TAG_REGEX, "")

        val decoded = decodeEntitiesSinglePass(withoutTags)
        return decoded.trim().takeIf { it.isNotEmpty() }
    }

    private fun decodeEntitiesSinglePass(input: String): String =
        HTML_ENTITY_REGEX.replace(input) { match ->
            val token = match.groupValues[1]
            when {
                token.startsWith("#x", ignoreCase = true) -> decodeCodePoint(token.substring(2), 16)
                token.startsWith("#") -> decodeCodePoint(token.substring(1), 10)
                else -> namedEntities[token.lowercase()]
            } ?: match.value
        }

    private fun decodeCodePoint(digits: String, radix: Int): String? {
        val codePoint = digits.toIntOrNull(radix) ?: return null
        if (!Character.isValidCodePoint(codePoint)) return null
        return String(Character.toChars(codePoint))
    }
}
