package com.sedate.qrku.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sedate.qrku.AppState
import com.sedate.qrku.core.common.constants.SeConst.TWO
import com.sedate.qrku.core.common.constants.SeConst.TWO_HUNDRED
import com.sedate.qrku.core.ui.navigation.SeDestination
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.resources.Res
import com.sedate.qrku.resources.history
import com.sedate.qrku.resources.scan
import com.sedate.qrku.resources.settings
import com.sedate.qrku.resources.write
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun NavigationBar(
	modifier: Modifier = Modifier,
	appState: AppState,
) {
	AnimatedVisibility(
		visible = appState.shouldShowBottomBar(),
		enter = slideInVertically(
			initialOffsetY = { it / Int.TWO }
		) + fadeIn(animationSpec = tween(durationMillis = Int.TWO_HUNDRED)),
		exit = slideOutVertically(
			targetOffsetY = { it / Int.TWO }
		) + fadeOut(animationSpec = tween(durationMillis = Int.TWO_HUNDRED))
	) {
		// Exact Kotolog compact BottomTabBar (no chunky Material3 pill)
		Column(
			modifier = modifier
				.fillMaxWidth()
				.background(colorScheme.surface)
		) {
			HorizontalDivider(
				thickness = SeDimen.Dp1,
				color = colorScheme.outlineVariant
			)
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.navigationBarsPadding()
					.padding(
						horizontal = SeDimen.Dp8,
						vertical = SeDimen.Dp10
					),
				horizontalArrangement = Arrangement.SpaceAround,
				verticalAlignment = Alignment.CenterVertically
			) {
				appState.destination.forEach { destination ->
					val selected = appState.currentTopLevelDestination == destination
					val tint = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant

					Column(
						modifier = Modifier
							.weight(1f)
							.clickable(
								indication = null,
								interactionSource = remember { MutableInteractionSource() }
							) {
								appState.navigator.navigateToTopLevelDestination(destination)
							}
							.padding(vertical = 2.dp),
						horizontalAlignment = Alignment.CenterHorizontally,
						verticalArrangement = Arrangement.Center
					) {
						Box(
							modifier = Modifier.size(24.dp),
							contentAlignment = Alignment.Center
						) {
							Icon(
								imageVector = destination.icon,
								contentDescription = null,
								tint = tint,
								modifier = Modifier.size(22.dp)
							)
						}
						Spacer(modifier = Modifier.height(3.dp))
						Text(
							text = stringResource(getStringRes(destination)),
							style = typography.labelSmall.copy(
								fontSize = 11.sp,
								fontWeight = FontWeight.SemiBold
							),
							color = tint,
							maxLines = 1
						)
					}
				}
			}
		}
	}
}

private fun getStringRes(destination: SeDestination): StringResource {
	return when (destination) {
		SeDestination.SCAN -> Res.string.scan
		SeDestination.WRITE -> Res.string.write
		SeDestination.HISTORY -> Res.string.history
		SeDestination.SETTINGS -> Res.string.settings
	}
}
