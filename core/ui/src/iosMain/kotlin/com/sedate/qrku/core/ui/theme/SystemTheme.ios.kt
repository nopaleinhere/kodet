package com.sedate.qrku.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme as iosIsSystemInDarkTheme
import androidx.compose.runtime.Composable

@Composable
actual fun isSystemInDarkTheme(): Boolean = iosIsSystemInDarkTheme()

@Composable
actual fun ApplySystemBarStyle(darkTheme: Boolean) = Unit
