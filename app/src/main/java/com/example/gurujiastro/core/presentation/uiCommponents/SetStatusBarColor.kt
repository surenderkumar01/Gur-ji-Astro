package com.example.gurujiastro.core.presentation.uiCommponents

import android.app.Activity
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SetStatusBarColor(
    color: androidx.compose.ui.graphics.Color
) {

    val view = LocalView.current

    if (!view.isInEditMode) {

        SideEffect {

            val window =
                (view.context as Activity)
                    .window

            window.statusBarColor =
                color.toArgb()

            WindowCompat
                .getInsetsController(
                    window,
                    view
                ).isAppearanceLightStatusBars =
                false
        }
    }
}