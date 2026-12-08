package com.sedate.qrku.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object SeTextStyle {
	/* ============================================================
	 * HEADINGS (Kotolog / Kolaa crisp high-contrast scale)
	 * ============================================================ */
	val H1 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 30.sp,
		lineHeight = 38.sp,
		letterSpacing = (-0.4).sp
	)

	val H2 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 24.sp,
		lineHeight = 32.sp,
		letterSpacing = (-0.3).sp
	)

	val H3 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 22.sp,
		lineHeight = 28.sp,
		letterSpacing = (-0.3).sp
	)

	val H4 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 18.sp,
		lineHeight = 24.sp,
		letterSpacing = (-0.2).sp
	)

	val H5 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 16.5.sp,
		lineHeight = 22.sp,
		letterSpacing = (-0.1).sp
	)

	val H6 = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.SemiBold,
		fontSize = 15.sp,
		lineHeight = 20.sp
	)

	/* ============================================================
	 * BODY
	 * ============================================================ */
	val BodyLarge = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Normal,
		fontSize = 15.sp,
		lineHeight = 22.sp
	)

	val BodyMedium = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Normal,
		fontSize = 13.5.sp,
		lineHeight = 19.sp
	)

	val BodySmall = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Normal,
		fontSize = 12.sp,
		lineHeight = 16.sp
	)

	/* ============================================================
	 * LABEL / CAPTION
	 * ============================================================ */
	val LabelLarge = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 14.sp,
		lineHeight = 18.sp,
		letterSpacing = 0.1.sp
	)

	val LabelMedium = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.SemiBold,
		fontSize = 12.sp,
		lineHeight = 16.sp
	)

	val LabelSmall = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Medium,
		fontSize = 11.sp,
		lineHeight = 14.sp
	)

	/* ============================================================
	 * BUTTON / ACTION
	 * ============================================================ */
	val ButtonLarge = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 15.sp,
		lineHeight = 20.sp,
		letterSpacing = 0.1.sp
	)

	val ButtonMedium = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 14.sp,
		lineHeight = 18.sp
	)

	val ButtonSmall = TextStyle(
		fontFamily = SeFontFamily,
		fontWeight = FontWeight.Bold,
		fontSize = 13.5.sp,
		lineHeight = 18.sp
	)

	/* ============================================================
	 * HELPER
	 * ============================================================ */
	fun disabled(style: TextStyle): TextStyle =
		style.copy(
			color = style.color.copy(alpha = 0.45f)
		)
}

internal val SeTypography = Typography(
	headlineLarge = SeTextStyle.H1,
	headlineMedium = SeTextStyle.H2,
	headlineSmall = SeTextStyle.H3,

	titleLarge = SeTextStyle.H4,
	titleMedium = SeTextStyle.H5,
	titleSmall = SeTextStyle.H6,

	bodyLarge = SeTextStyle.BodyLarge,
	bodyMedium = SeTextStyle.BodyMedium,
	bodySmall = SeTextStyle.BodySmall,

	labelLarge = SeTextStyle.LabelLarge,
	labelMedium = SeTextStyle.LabelMedium,
	labelSmall = SeTextStyle.LabelSmall
)

private val SeFontFamily = FontFamily.Default
