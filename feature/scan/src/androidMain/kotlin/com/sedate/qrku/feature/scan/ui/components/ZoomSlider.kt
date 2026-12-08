package com.sedate.qrku.feature.scan.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.sedate.qrku.core.common.constants.SeConst.FIFTY
import com.sedate.qrku.core.common.constants.SeConst.ZERO_POINT_ONE
import com.sedate.qrku.core.ui.theme.KodetColors
import com.sedate.qrku.core.ui.utils.SeDimen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZoomSlider(
	value: Float,
	onValueChange: (Float) -> Unit,
	valueRange: ClosedFloatingPointRange<Float>,
	modifier: Modifier = Modifier
) {
	val pillShape = RoundedCornerShape(SeDimen.Dp24)

	Row(
		modifier = modifier
			.fillMaxWidth()
			.padding(horizontal = SeDimen.Dp24)
			.clip(pillShape)
			.background(Color.Black.copy(alpha = 0.45f))
			.border(
				width = SeDimen.Dp1,
				color = Color.White.copy(alpha = 0.18f),
				shape = pillShape
			)
			.padding(
				horizontal = SeDimen.Dp14,
				vertical = SeDimen.Dp6
			),
		verticalAlignment = Alignment.CenterVertically
	) {
		Icon(
			imageVector = Icons.Default.Remove,
			contentDescription = "zoom_out",
			tint = Color.White,
			modifier = Modifier
				.size(SeDimen.Dp22)
				.clickable {
					val newValue = (value - Float.ZERO_POINT_ONE).coerceIn(
						valueRange.start,
						valueRange.endInclusive
					)
					onValueChange(newValue)
				}
		)

		Slider(
			value = value,
			onValueChange = onValueChange,
			valueRange = valueRange,
			modifier = Modifier
				.weight(1f)
				.padding(horizontal = SeDimen.Dp8),
			thumb = {
				Box(
					modifier = Modifier
						.size(SeDimen.Dp18)
						.background(Color.White, CircleShape)
						.border(SeDimen.Dp2, KodetColors.DarkPrimary, CircleShape)
				)
			},
			track = { sliderPositions ->
				SliderDefaults.Track(
					sliderState = sliderPositions,
					colors = SliderDefaults.colors(
						activeTrackColor = KodetColors.DarkPrimary,
						inactiveTrackColor = Color.White.copy(alpha = 0.28f)
					),
					modifier = Modifier
						.height(SeDimen.Dp5)
						.clip(RoundedCornerShape(Int.FIFTY))
				)
			}
		)

		Icon(
			imageVector = Icons.Default.Add,
			contentDescription = "zoom_in",
			tint = Color.White,
			modifier = Modifier
				.size(SeDimen.Dp22)
				.clickable {
					val newValue = (value + Float.ZERO_POINT_ONE).coerceIn(
						valueRange.start,
						valueRange.endInclusive
					)
					onValueChange(newValue)
				}
		)
	}
}
