package com.sedate.qrku.core.ui.material.dialog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.sedate.qrku.core.common.constants.SeConst.TWO
import com.sedate.qrku.core.common.constants.SeConst.ZERO_POINT_FOURTY_EIGHT
import com.sedate.qrku.core.ui.theme.KodetColors
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun SeBottomDialog(
	icon: ImageVector,
	title: String,
	message: String,
	description: String? = null,
	confirmText: String = "Open",
	cancelText: String = "Cancel",
	onConfirm: () -> Unit,
	onDismiss: () -> Unit
) {
	Dialog(
		onDismissRequest = onDismiss,
		properties = DialogProperties(
			usePlatformDefaultWidth = false
		)
	) {
		Box(
			modifier = Modifier
				.fillMaxSize()
				.background(Color.Black.copy(alpha = Float.ZERO_POINT_FOURTY_EIGHT))
				.clickable(
					indication = null,
					interactionSource = remember { MutableInteractionSource() }
				) { onDismiss() }
				.padding(horizontal = SeDimen.Dp24),
			contentAlignment = Alignment.Center
		) {
			// KolaaDialog unified centered shell
			Surface(
				modifier = Modifier
					.fillMaxWidth()
					.widthIn(max = 340.dp)
					.clickable(enabled = false) {},
				shape = RoundedCornerShape(SeDimen.Dp24),
				color = MaterialTheme.colorScheme.surface,
				border = BorderStroke(SeDimen.Dp1, MaterialTheme.colorScheme.outlineVariant),
				shadowElevation = SeDimen.Dp12
			) {
				Column(
					modifier = Modifier
						.fillMaxWidth()
						.padding(
							start = SeDimen.Dp24,
							end = SeDimen.Dp24,
							top = SeDimen.Dp26,
							bottom = SeDimen.Dp22
						),
					horizontalAlignment = Alignment.CenterHorizontally
				) {
					Box(
						modifier = Modifier
							.size(58.dp)
							.background(
								color = MaterialTheme.colorScheme.primaryContainer,
								shape = CircleShape
							),
						contentAlignment = Alignment.Center
					) {
						Icon(
							imageVector = icon,
							contentDescription = null,
							tint = MaterialTheme.colorScheme.primary,
							modifier = Modifier.size(SeDimen.Dp28)
						)
					}

					Spacer(Modifier.height(SeDimen.Dp16))

					Text(
						text = title,
						style = MaterialTheme.typography.titleLarge,
						color = MaterialTheme.colorScheme.onSurface,
						textAlign = TextAlign.Center
					)

					Spacer(Modifier.height(SeDimen.Dp8))

					Text(
						text = message,
						style = MaterialTheme.typography.titleSmall,
						color = MaterialTheme.colorScheme.primary,
						textAlign = TextAlign.Center
					)

					description?.let {
						Spacer(Modifier.height(SeDimen.Dp4))
						Text(
							text = it,
							style = MaterialTheme.typography.bodyMedium,
							color = MaterialTheme.colorScheme.onSurfaceVariant,
							textAlign = TextAlign.Center,
							maxLines = Int.TWO,
							overflow = TextOverflow.Ellipsis
						)
					}

					Spacer(Modifier.height(SeDimen.Dp16))

					Box(
						modifier = Modifier
							.fillMaxWidth()
							.background(
								color = MaterialTheme.colorScheme.secondaryContainer,
								shape = RoundedCornerShape(SeDimen.Dp12)
							)
							.border(
								width = SeDimen.Dp1,
								color = KodetColors.AmberBorder,
								shape = RoundedCornerShape(SeDimen.Dp12)
							)
							.padding(
								horizontal = SeDimen.Dp12,
								vertical = SeDimen.Dp10
							)
					) {
						Text(
							text = "Be careful with unknown links",
							style = MaterialTheme.typography.labelMedium,
							color = MaterialTheme.colorScheme.onSecondaryContainer,
							textAlign = TextAlign.Center,
							modifier = Modifier.fillMaxWidth()
						)
					}

					Spacer(Modifier.height(SeDimen.Dp22))

					Row(
						modifier = Modifier.fillMaxWidth(),
						horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp10)
					) {
						OutlinedButton(
							onClick = onDismiss,
							modifier = Modifier
								.weight(1f)
								.height(SeDimen.Dp46),
							shape = RoundedCornerShape(SeDimen.Dp12),
							border = BorderStroke(SeDimen.Dp1, MaterialTheme.colorScheme.outlineVariant),
							colors = ButtonDefaults.outlinedButtonColors(
								containerColor = MaterialTheme.colorScheme.background,
								contentColor = MaterialTheme.colorScheme.onSurface
							)
						) {
							Text(
								text = cancelText,
								style = MaterialTheme.typography.labelLarge
							)
						}

						Button(
							onClick = onConfirm,
							modifier = Modifier
								.weight(1f)
								.height(SeDimen.Dp46),
							shape = RoundedCornerShape(SeDimen.Dp12),
							colors = ButtonDefaults.buttonColors(
								containerColor = MaterialTheme.colorScheme.primary,
								contentColor = Color.White
							),
							elevation = ButtonDefaults.buttonElevation(defaultElevation = SeDimen.Dp0)
						) {
							Text(
								text = confirmText,
								style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
							)
						}
					}
				}
			}
		}
	}
}
