package com.sedate.qrku.feature.write.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun TabBar(
	selectedIndex: Int,
	onSelected: (Int) -> Unit
) {
	val tabs = listOf(
		"QR Code",
		"Barcode"
	)

	// Kotolog SoftSegment pill switcher
	Box(
		modifier = Modifier
			.fillMaxWidth()
			.background(colorScheme.background)
			.padding(
				horizontal = SeDimen.Dp16,
				vertical = SeDimen.Dp12
			)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(SeDimen.Dp14))
				.background(colorScheme.surfaceVariant)
				.border(
					width = SeDimen.Dp1,
					color = colorScheme.outlineVariant,
					shape = RoundedCornerShape(SeDimen.Dp14)
				)
				.padding(SeDimen.Dp4)
		) {
			tabs.forEachIndexed { index, title ->
				val selected = selectedIndex == index
				val itemShape = RoundedCornerShape(SeDimen.Dp10)

				Box(
					modifier = Modifier
						.weight(1f)
						.height(SeDimen.Dp38)
						.clip(itemShape)
						.background(
							if (selected) colorScheme.surface else Color.Transparent
						)
						.then(
							if (selected) {
								Modifier.border(
									width = SeDimen.Dp1,
									color = colorScheme.outlineVariant,
									shape = itemShape
								)
							} else Modifier
						)
						.clickable { onSelected(index) },
					contentAlignment = Alignment.Center
				) {
					Text(
						text = title,
						style = typography.labelLarge.copy(
							fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
						),
						color = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant
					)
				}
			}
		}
	}
}
