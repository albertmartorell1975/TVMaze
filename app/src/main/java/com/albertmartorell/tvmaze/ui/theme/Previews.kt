package com.albertmartorell.tvmaze.ui.theme

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = "Oscuro (ES)",
    group = "Theme",
    locale = "es",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
annotation class TVMazeThemePreview

@Preview(
    name = "Oscuro Fuente 2.0x (ES)",
    group = "Accessibility",
    locale = "es",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    fontScale = 2.0f,
    showBackground = true,
)
annotation class TVMazeAccessibilityPreview

@Preview(
    name = "Móvil compacto",
    group = "Devices",
    device = "spec:width=360dp,height=800dp,dpi=440",
)
@Preview(
    name = "Móvil estándar",
    group = "Devices",
    device = "spec:width=411dp,height=891dp,dpi=420",
)
annotation class TVMazeDevicePreview
