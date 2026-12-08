package com.sedate.qrku.feature.settings.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.common.constants.SeConst.ONE
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.core.ui.utils.safeClickable

@Composable
fun SettingsClickableItem(
	title: String,
	subtitle: String? = null,
	onClick: () -> Unit,
	showTopDivider: Boolean = true
) {
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(top = SeDimen.Dp12)
			.safeClickable { onClick() }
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
			verticalAlignment = Alignment.CenterVertically
		) {
			Column(
				modifier = Modifier.weight(Float.ONE)
			) {
				Text(
					text = title,
					style = typography.bodyLarge.copy(
						fontSize = 14.sp,
						fontWeight = FontWeight.SemiBold
					),
					color = colorScheme.onSurface
				)
				subtitle?.let {
					Spacer(modifier = Modifier.height(SeDimen.Dp2))
					Text(
						text = it,
						style = typography.bodySmall.copy(fontSize = 12.sp),
						color = colorScheme.onSurfaceVariant
					)
				}
			}
			Icon(
				imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
				contentDescription = null,
				tint = colorScheme.onSurfaceVariant
			)
		}
	}
}
