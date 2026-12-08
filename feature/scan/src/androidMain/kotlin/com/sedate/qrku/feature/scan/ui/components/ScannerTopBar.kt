package com.sedate.qrku.feature.scan.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.sedate.qrku.core.ui.theme.KodetColors
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun ScannerTopBar(
	modifier: Modifier = Modifier,
	isFlash: Boolean,
	onFlashClick: () -> Unit,
	onGalleryClick: () -> Unit
) {
	Row(
		modifier = modifier
			.fillMaxWidth()
			.statusBarsPadding()
			.padding(
				horizontal = SeDimen.Dp16,
				vertical = SeDimen.Dp12
			),
		horizontalArrangement = Arrangement.End,
		verticalAlignment = Alignment.CenterVertically
	) {
		Box(
			modifier = Modifier
				.size(SeDimen.Dp44)
				.clip(CircleShape)
				.background(
					if (isFlash) KodetColors.AmberBright.copy(alpha = 0.28f)
					else Color.Black.copy(alpha = 0.45f)
				)
				.border(
					width = SeDimen.Dp1,
					color = if (isFlash) KodetColors.AmberBright else Color.White.copy(alpha = 0.22f),
					shape = CircleShape
				),
			contentAlignment = Alignment.Center
		) {
			IconButton(onClick = onFlashClick) {
				Icon(
					imageVector = if (isFlash) Icons.Filled.FlashOn else Icons.Filled.FlashOff,
					contentDescription = "FLASH_IC",
					tint = if (isFlash) Color(0xFFFDE68A) else Color.White
				)
			}
		}

		Spacer(modifier = Modifier.width(SeDimen.Dp10))

		Box(
			modifier = Modifier
				.size(SeDimen.Dp44)
				.clip(CircleShape)
				.background(Color.Black.copy(alpha = 0.45f))
				.border(
					width = SeDimen.Dp1,
					color = Color.White.copy(alpha = 0.22f),
					shape = CircleShape
				),
			contentAlignment = Alignment.Center
		) {
			IconButton(onClick = onGalleryClick) {
				Icon(
					imageVector = Icons.Filled.PhotoLibrary,
					contentDescription = "GALLERY_IC",
					tint = Color.White
				)
			}
		}
	}
}
