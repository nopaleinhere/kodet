package com.sedate.qrku.core.ui.material.button

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.sedate.qrku.core.ui.theme.KodetColors
import com.sedate.qrku.core.ui.theme.SeTextStyle
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun SeButton(
	text: String,
	modifier: Modifier = Modifier,
	enabled: Boolean = true,
	loading: Boolean = false,
	onClick: () -> Unit
) {
	val isActive = enabled && loading.not()
	val shape = RoundedCornerShape(SeDimen.Dp14)

	Box(
		modifier = modifier
			.fillMaxWidth()
			.height(SeDimen.Dp50)
			.alpha(if (isActive) 1f else 0.55f)
			.clip(shape)
			.background(
				brush = Brush.horizontalGradient(
					colors = listOf(
						KodetColors.PrimaryBright,
						KodetColors.Primary,
						KodetColors.PrimaryDark
					)
				)
			)
			.border(
				width = SeDimen.Dp1,
				color = Color.White.copy(alpha = 0.24f),
				shape = shape
			)
			.clickable(enabled = isActive, onClick = onClick)
			.padding(horizontal = SeDimen.Dp16),
		contentAlignment = Alignment.Center
	) {
		if (loading) {
			CircularProgressIndicator(
				strokeWidth = SeDimen.Dp2,
				modifier = Modifier.size(SeDimen.Dp20),
				color = Color.White
			)
		} else {
			Row(
				horizontalArrangement = Arrangement.Center,
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = text,
					style = SeTextStyle.ButtonLarge,
					color = Color.White
				)
			}
		}
	}
}
