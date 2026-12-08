package com.sedate.qrku.core.ui.theme

import androidx.compose.runtime.Composable

@Composable
expect fun isSystemInDarkTheme(): Boolean

@Composable
expect fun ApplySystemBarStyle(darkTheme: Boolean)
