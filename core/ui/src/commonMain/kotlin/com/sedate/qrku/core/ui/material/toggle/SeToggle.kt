package com.sedate.qrku.core.ui.material.toggle

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sedate.qrku.core.common.constants.SeConst.FOUR_HUNDRED
import com.sedate.qrku.core.common.constants.SeConst.TWO_HUNDRED_FIFTY
import com.sedate.qrku.core.common.constants.SeConst.ZERO_POINT_SEVEN
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun SeToggle(
	checked: Boolean,
	onCheckedChange: (Boolean) -> Unit,
	modifier: Modifier = Modifier
) {
	val transition = updateTransition(
		checked,
		label = "switch"
	)

	val thumbOffset by transition.animateDp(
		label = "thumb_offset",
		transitionSpec = {
			spring(
				dampingRatio = Float.ZERO_POINT_SEVEN,
				stiffness = Float.FOUR_HUNDRED
			)
		}
	) { if (it) 23.dp else 3.dp }

	// Matched to Kodet's primary Sky Blue accent (#38BDF8 dark / #0284C7 light)
	val trackColor by transition.animateColor(
		label = "track_color",
		transitionSpec = { tween(Int.TWO_HUNDRED_FIFTY) }
	) { if (it) colorScheme.primary else colorScheme.outline }

	Box(
		modifier = modifier
			.width(46.dp)
			.height(26.dp)
			.clip(CircleShape)
			.background(trackColor)
			.clickable(
				indication = null,
				interactionSource = remember { MutableInteractionSource() }
			) { onCheckedChange(checked.not()) },
		contentAlignment = Alignment.CenterStart
	) {
		Box(
			modifier = Modifier
				.padding(start = thumbOffset)
				.size(20.dp)
				.shadow(
					elevation = SeDimen.Dp2,
					shape = CircleShape
				)
				.clip(CircleShape)
				.background(Color.White)
		)
	}
}
