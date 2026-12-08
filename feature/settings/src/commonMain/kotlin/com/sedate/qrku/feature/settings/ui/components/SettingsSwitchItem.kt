package com.sedate.qrku.feature.settings.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.ui.material.toggle.SeToggle
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.core.ui.utils.safeClickable

@Composable
fun SettingsSwitchItem(
	title: String,
	icon: Painter,
	checked: Boolean,
	onCheckedChange: (Boolean) -> Unit,
	subtitle: String? = null,
	showTopDivider: Boolean = true
) {
	// Exact Kotolog .SettingBlock style (top hairline divider, label + muted subtitle + switch)
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(top = SeDimen.Dp12)
			.safeClickable { onCheckedChange(checked.not()) }
	) {
		if (showTopDivider) {
			HorizontalDivider(
				thickness = SeDimen.Dp1,
				color = colorScheme.outlineVariant
			)
			Spacer(Modifier.height(SeDimen.Dp12))
		}

		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			Column(modifier = Modifier.weight(1f)) {
				Text(
					text = title,
					style = typography.bodyLarge.copy(
						fontSize = 14.sp,
						fontWeight = FontWeight.SemiBold
					),
					color = colorScheme.onSurface
				)
				subtitle?.let {
					Spacer(Modifier.height(SeDimen.Dp2))
					Text(
						text = it,
						style = typography.bodySmall.copy(fontSize = 12.sp),
						color = colorScheme.onSurfaceVariant
					)
				}
			}
			Spacer(Modifier.width(SeDimen.Dp12))
			SeToggle(
				checked = checked,
				onCheckedChange = onCheckedChange,
			)
		}
	}
}
