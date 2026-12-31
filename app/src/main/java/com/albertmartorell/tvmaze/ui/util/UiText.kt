package com.albertmartorell.tvmaze.ui.util

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

/**
 * UI-layer text wrapper carrying either a dynamic string or a string resource ID.
 * Keeps ViewModels decoupled from Android Context and localization APIs.
 */
sealed interface UiText {
    data class DynamicString(val value: String) : UiText
    data class StringResource(@get:StringRes val resId: Int) : UiText

    @Composable
    fun asString(): String = when (this) {
        is DynamicString -> value
        is StringResource -> stringResource(resId)
    }
}
