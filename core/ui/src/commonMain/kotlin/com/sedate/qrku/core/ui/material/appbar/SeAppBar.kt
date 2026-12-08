package com.sedate.qrku.core.ui.material.appbar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun SeAppBar(
	state: AppBarState,
	modifier: Modifier = Modifier,
	onBackClick: () -> Unit = {},
) {
	Column(
		modifier = modifier
			.fillMaxWidth()
			.background(colorScheme.background)
	) {
		if (state.type == AppBarType.SUB_LEVEL) {
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.statusBarsPadding()
					.padding(
						horizontal = SeDimen.Dp14,
						vertical = SeDimen.Dp12
					),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.SpaceBetween
			) {
				Box(
					modifier = Modifier
						.size(SeDimen.Dp36)
						.clip(RoundedCornerShape(SeDimen.Dp10))
						.background(colorScheme.surface)
						.border(
							width = SeDimen.Dp1,
							color = colorScheme.outlineVariant,
							shape = RoundedCornerShape(SeDimen.Dp10)
						)
						.clickable(onClick = onBackClick),
					contentAlignment = Alignment.Center
				) {
					Icon(
						imageVector = Icons.Filled.ArrowBackIosNew,
						contentDescription = "BACK_IC",
						tint = colorScheme.onSurface,
						modifier = Modifier.size(SeDimen.Dp16)
					)
				}

				Text(
					text = state.title,
					style = typography.titleMedium.copy(
						fontSize = 16.sp,
						fontWeight = FontWeight.Bold
					),
					color = colorScheme.onBackground,
					maxLines = 1,
					overflow = TextOverflow.Ellipsis,
					textAlign = TextAlign.Center,
					modifier = Modifier
						.weight(1f)
						.padding(horizontal = SeDimen.Dp12)
				)

				Spacer(modifier = Modifier.size(SeDimen.Dp36))
			}
		} else {
			Column(
				modifier = Modifier
					.fillMaxWidth()
					.statusBarsPadding()
					.padding(
						horizontal = SeDimen.Dp18,
						vertical = SeDimen.Dp14
					)
			) {
				Text(
					text = state.title,
					style = typography.titleLarge.copy(
						fontSize = 18.sp,
						fontWeight = FontWeight.Bold
					),
					color = colorScheme.onBackground,
					maxLines = 1,
					overflow = TextOverflow.Ellipsis
				)
			}
		}

		HorizontalDivider(
			thickness = SeDimen.Dp1,
			color = colorScheme.outlineVariant
		)
	}
}
