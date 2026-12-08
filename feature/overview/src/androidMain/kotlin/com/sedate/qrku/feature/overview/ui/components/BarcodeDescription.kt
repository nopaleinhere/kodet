package com.sedate.qrku.feature.overview.ui.components

import android.graphics.Bitmap
import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.common.constants.BarcodeType
import com.sedate.qrku.core.common.constants.SeConst.FIVE_HUNDRED_TWELVE
import com.sedate.qrku.core.common.constants.SeConst.ONE
import com.sedate.qrku.core.common.utils.getCurrentDateTimeFormatted
import com.sedate.qrku.core.ui.utils.QrGenerator
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.core.ui.utils.buildKodetFileName
import com.sedate.qrku.core.ui.utils.saveBitmapToGallery
import com.sedate.qrku.core.ui.utils.shareBitmap
import com.sedate.qrku.core.ui.utils.typeFormat
import com.sedate.qrku.feature.overview.data.VCardData
import com.sedate.qrku.feature.overview.data.toVCardData
import kotlinx.coroutines.launch

@Suppress("ParamsComparedByRef")
@Composable
internal fun BarcodeDescription(
	qrImage: Bitmap?,
	raw: String,
	actionType: BarcodeType.Action,
	originAction: String? = null,
	contentType: String,
	type: String,
	format: Int?,
	date: Long?,
) {
	val context = LocalContext.current
	val scope = rememberCoroutineScope()
	val isVirtualCard = contentType == "Virtual Card"
	var captureVCard by remember { mutableStateOf<suspend () -> Bitmap?>({ null }) }
	val selected = remember(isVirtualCard) { mutableStateOf(isVirtualCard) }
	val currentDate = getCurrentDateTimeFormatted(date)
	val typeFormat = typeFormat(format)
	val actionLabel = when {
		!originAction.isNullOrBlank() -> originAction.lowercase()
		actionType == BarcodeType.Action.CREATE -> "create"
		else -> "scan"
	}
	val exportContentType = type.ifEmpty { contentType }

	Box(
		modifier = Modifier.fillMaxWidth(),
		contentAlignment = Alignment.Center
	) {
		val isDark = colorScheme.background.red < 0.5f
		val heroGradient = if (isDark) {
			listOf(Color(0xFF131C2E), Color(0xFF0F172A))
		} else {
			listOf(Color(0xFFFFFFFF), Color(0xFFE0F2FE))
		}

		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(SeDimen.Dp20))
				.background(
					brush = Brush.linearGradient(colors = heroGradient)
				)
				.border(
					width = SeDimen.Dp1,
					color = colorScheme.primary.copy(alpha = 0.25f),
					shape = RoundedCornerShape(SeDimen.Dp20)
				)
				.padding(SeDimen.Dp20),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			if (isVirtualCard) {
				VCardModeToggle(
					showCard = selected.value,
					onSelectMode = { selected.value = it }
				)
				Spacer(Modifier.height(SeDimen.Dp14))
			}

			SwitchBox(
				raw = raw,
				contentType = contentType,
				format = format,
				qrImage = qrImage,
				selected = selected,
				onCaptureReady = { capture ->
					captureVCard = capture
				}
			)

			Spacer(Modifier.height(SeDimen.Dp16))

			Text(
				text = "${
					type
						.ifEmpty { contentType }
						.uppercase()
				} · $typeFormat",
				style = typography.titleMedium,
				color = colorScheme.onSurface,
				fontWeight = FontWeight.Bold
			)

			Spacer(Modifier.height(SeDimen.Dp4))

			Text(
				text = currentDate,
				style = typography.bodyMedium,
				color = colorScheme.onSurfaceVariant
			)

			Spacer(Modifier.height(SeDimen.Dp20))

			ButtonSegmented(
				onSave = {
					scope.launch {
						val bitmapToSave = if (selected.value && isVirtualCard) {
							captureVCard()
						} else {
							qrImage
						}

						bitmapToSave?.let {
							val filename = buildKodetFileName(
								contentType = exportContentType,
								action = actionLabel,
								timestampMillis = date
							)
							saveBitmapToGallery(context, it, filename)

							Toast
								.makeText(
									context,
									"Tersimpan: $filename",
									Toast.LENGTH_SHORT
								)
								.show()
						}
					}
				},
				onShare = {
					scope.launch {
						val bitmapToShare = if (selected.value && isVirtualCard) {
							captureVCard()
						} else {
							qrImage
						}

						bitmapToShare?.let {
							val filename = buildKodetFileName(
								contentType = exportContentType,
								action = actionLabel,
								timestampMillis = date
							)
							shareBitmap(
								context,
								it,
								filename
							)
						}
					}
				}
			)
		}
	}
}

@Composable
private fun VCardModeToggle(
	showCard: Boolean,
	onSelectMode: (Boolean) -> Unit
) {
	val trackShape = RoundedCornerShape(SeDimen.Dp12)
	val pillShape = RoundedCornerShape(SeDimen.Dp9)

	Row(
		modifier = Modifier
			.clip(trackShape)
			.background(colorScheme.surfaceVariant.copy(alpha = 0.85f))
			.border(
				width = SeDimen.Dp1,
				color = colorScheme.outlineVariant,
				shape = trackShape
			)
			.padding(SeDimen.Dp3),
		horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp4)
	) {
		ModeToggleItem(
			label = "Kartu Nama",
			icon = Icons.Default.Badge,
			selected = showCard,
			shape = pillShape,
			onClick = { onSelectMode(true) }
		)
		ModeToggleItem(
			label = "QR Code",
			icon = Icons.Default.QrCode2,
			selected = !showCard,
			shape = pillShape,
			onClick = { onSelectMode(false) }
		)
	}
}

@Composable
private fun ModeToggleItem(
	label: String,
	icon: ImageVector,
	selected: Boolean,
	shape: RoundedCornerShape,
	onClick: () -> Unit
) {
	Row(
		modifier = Modifier
			.clip(shape)
			.background(if (selected) colorScheme.surface else Color.Transparent)
			.clickable(onClick = onClick)
			.padding(
				horizontal = SeDimen.Dp12,
				vertical = SeDimen.Dp6
			),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp6)
	) {
		Icon(
			imageVector = icon,
			contentDescription = null,
			tint = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant,
			modifier = Modifier.size(SeDimen.Dp15)
		)
		Text(
			text = label,
			style = typography.labelMedium.copy(
				fontSize = 12.sp,
				fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
			),
			color = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant
		)
	}
}

@Composable
private fun SwitchBox(
	raw: String,
	contentType: String,
	format: Int?,
	qrImage: Bitmap?,
	selected: MutableState<Boolean>,
	onCaptureReady: (suspend () -> Bitmap?) -> Unit
) {
	val graphicsLayer = rememberGraphicsLayer()
	val qrImageVCard = remember { mutableStateOf<Bitmap?>(null) }
	val isVirtualCard = contentType == "Virtual Card"
	val vCardData = remember(raw) {
		raw.toVCardData()
	}

	LaunchedEffect(graphicsLayer) {
		onCaptureReady {
			graphicsLayer.toImageBitmap().asAndroidBitmap()
		}
	}

	LaunchedEffect(selected.value, raw, format) {
		if (selected.value.not()) return@LaunchedEffect
		if (qrImageVCard.value != null) return@LaunchedEffect

		QrGenerator.generate(
			text = raw,
			format = format,
			size = Int.FIVE_HUNDRED_TWELVE,
			colors = listOf("#FFFFFF", "#0F172A"),
			onType = {},
			onCapture = { qrImageVCard.value = it }
		)
	}

	Box(contentAlignment = Alignment.Center) {
		AnimatedContent(
			targetState = selected.value,
			transitionSpec = { fadeIn() togetherWith fadeOut() },
			label = "box_animation"
		) { isSelected ->
			SwitchBoxContent(
				isSelected = isSelected,
				isVirtualCard = isVirtualCard,
				data = vCardData,
				qrBitmap = qrImage,
				qrBitmapVCard = qrImageVCard.value,
				graphicsLayer = graphicsLayer,
				onToggle = {
					if (isVirtualCard) selected.value = selected.value.not()
				}
			)
		}
	}
}

@Composable
private fun SwitchBoxContent(
	isSelected: Boolean,
	isVirtualCard: Boolean,
	data: VCardData,
	qrBitmap: Bitmap?,
	qrBitmapVCard: Bitmap?,
	graphicsLayer: GraphicsLayer,
	onToggle: () -> Unit
) {
	if (isSelected && isVirtualCard) {
		qrBitmapVCard?.let { bitmap ->
			VCardSegmented(
				modifier = Modifier.drawWithContent {
					graphicsLayer.record {
						this@drawWithContent.drawContent()
					}
					drawLayer(graphicsLayer)
				},
				data = data,
				qrBitmap = bitmap.asImageBitmap(),
				rounded = true,
				onClick = onToggle
			)
		}
	} else {
		qrBitmap?.let { bitmap ->
			QrBoxContent(
				qrBitmap = bitmap,
				enabled = isVirtualCard,
				onClick = onToggle
			)
		}
	}
}

@Composable
private fun QrBoxContent(
	qrBitmap: Bitmap,
	enabled: Boolean,
	onClick: () -> Unit
) {
	Box(
		modifier = Modifier
			.height(SeDimen.Dp180)
			.clip(RoundedCornerShape(SeDimen.Dp15))
			.background(Color.White)
			.clickable(enabled = enabled) { onClick() }
			.padding(SeDimen.Dp12),
		contentAlignment = Alignment.Center
	) {
		Image(
			bitmap = qrBitmap.asImageBitmap(),
			contentDescription = null,
			modifier = Modifier.fillMaxWidth()
		)
	}
}

@Composable
private fun VCardSegmented(
	modifier: Modifier = Modifier,
	data: VCardData,
	qrBitmap: ImageBitmap,
	rounded: Boolean = true,
	clickable: Boolean = true,
	onClick: () -> Unit = {},
) {
	val shape = if (rounded) {
		RoundedCornerShape(SeDimen.Dp18)
	} else {
		RectangleShape
	}

	val cardGradient = Brush.linearGradient(
		colors = listOf(
			Color(0xFF0B1120),
			Color(0xFF162238),
			Color(0xFF0E1729)
		)
	)
	val borderBrush = Brush.linearGradient(
		colors = listOf(
			Color(0xFF38BDF8).copy(alpha = 0.45f),
			Color.White.copy(alpha = 0.08f),
			Color(0xFF38BDF8).copy(alpha = 0.22f)
		)
	)

	val initials = remember(data.name) {
		data.name
			.trim()
			.split(Regex("\\s+"))
			.filter { it.isNotBlank() }
			.take(2)
			.mapNotNull { it.firstOrNull()?.uppercaseChar() }
			.joinToString("")
			.ifEmpty { "K" }
	}

	val roleLine = remember(data.position, data.company) {
		listOf(data.position.trim(), data.company.trim())
			.filter { it.isNotEmpty() }
			.joinToString(" · ")
	}

	val contactRows = remember(data.numberPhone, data.email, data.address) {
		buildList {
			if (data.numberPhone.isNotBlank()) add(Triple(Icons.Default.Phone, data.numberPhone.trim(), 1))
			if (data.email.isNotBlank()) add(Triple(Icons.Default.Email, data.email.trim(), 2))
			if (data.address.isNotBlank()) add(Triple(Icons.Default.LocationOn, data.address.trim(), 4))
		}
	}

	// Standard ID-1 / Business Card aspect ratio (85.6mm x 53.98mm = 1.586)
	BoxWithConstraints(
		modifier = modifier
			.fillMaxWidth()
			.aspectRatio(1.586f)
			.clip(shape)
			.background(brush = cardGradient)
			.then(
				if (rounded) {
					Modifier.border(
						width = SeDimen.Dp1,
						brush = borderBrush,
						shape = shape
					)
				} else {
					Modifier
				}
			)
			.clickable(enabled = clickable) { onClick() }
	) {
		val scale = (maxWidth.value / 336f).coerceIn(0.80f, 1.15f)
		val horizontalPad = (16f * scale).dp
		val verticalPad = (13f * scale).dp
		val avatarSize = (36f * scale).dp
		val qrBoxSize = (70f * scale).dp

		VCardAmbientDecoration(modifier = Modifier.matchParentSize())

		Column(
			modifier = Modifier
				.fillMaxSize()
				.padding(
					horizontal = horizontalPad,
					vertical = verticalPad
				)
		) {
			// Header: Initials Avatar + Identity (Name, Position, Full Organization)
			Row(
				modifier = Modifier.fillMaxWidth(),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy((10f * scale).dp)
			) {
				Box(
					modifier = Modifier
						.size(avatarSize)
						.clip(RoundedCornerShape((10f * scale).dp))
						.background(
							Brush.linearGradient(
								colors = listOf(
									Color(0xFF0284C7).copy(alpha = 0.35f),
									Color(0xFF38BDF8).copy(alpha = 0.18f)
								)
							)
						)
						.border(
							width = SeDimen.Dp1,
							color = Color(0xFF38BDF8).copy(alpha = 0.45f),
							shape = RoundedCornerShape((10f * scale).dp)
						),
					contentAlignment = Alignment.Center
				) {
					Text(
						text = initials,
						style = typography.labelLarge.copy(
							fontSize = (13f * scale).sp,
							fontWeight = FontWeight.Bold,
							letterSpacing = 0.5.sp
						),
						color = Color(0xFFE0F2FE)
					)
				}

				Column(modifier = Modifier.weight(Float.ONE)) {
					Text(
						text = data.name.ifBlank { "Tanpa Nama" },
						style = typography.titleMedium.copy(
							fontSize = (15.5f * scale).sp,
							lineHeight = (19f * scale).sp,
							fontWeight = FontWeight.Bold,
							letterSpacing = (-0.2).sp
						),
						color = Color(0xFFF8FAFC),
						maxLines = 1,
						overflow = TextOverflow.Ellipsis
					)

					if (roleLine.isNotEmpty()) {
						Spacer(Modifier.height((2f * scale).dp))
						Text(
							text = roleLine,
							style = typography.labelMedium.copy(
								fontSize = (11.5f * scale).sp,
								lineHeight = (14.5f * scale).sp,
								fontWeight = FontWeight.Medium
							),
							color = Color(0xFF38BDF8),
							maxLines = 2,
							overflow = TextOverflow.Ellipsis
						)
					}
				}
			}

			Spacer(Modifier.height((8f * scale).dp))

			HorizontalDivider(
				thickness = 0.75.dp,
				color = Color.White.copy(alpha = 0.10f)
			)

			Spacer(Modifier.height((8f * scale).dp))

			// Footer uses all remaining height: Full Contact details (left) + QR & KODET (right)
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.weight(Float.ONE),
				horizontalArrangement = Arrangement.spacedBy((12f * scale).dp),
				verticalAlignment = Alignment.Bottom
			) {
				Column(
					modifier = Modifier
						.weight(Float.ONE)
						.fillMaxHeight(),
					verticalArrangement = Arrangement.spacedBy(
						space = (5f * scale).dp,
						alignment = Alignment.CenterVertically
					)
				) {
					contactRows.forEach { (icon, value, maxLines) ->
						ContactItem(
							icon = icon,
							text = value,
							maxLines = maxLines,
							scale = scale
						)
					}
				}

				Column(
					horizontalAlignment = Alignment.CenterHorizontally,
					verticalArrangement = Arrangement.spacedBy((4f * scale).dp)
				) {
					Box(
						modifier = Modifier
							.size(qrBoxSize)
							.clip(RoundedCornerShape((10f * scale).dp))
							.background(Color.White)
							.border(
								width = SeDimen.Dp1,
								color = Color.White.copy(alpha = 0.25f),
								shape = RoundedCornerShape((10f * scale).dp)
							)
							.padding((5f * scale).dp),
						contentAlignment = Alignment.Center
					) {
						Image(
							bitmap = qrBitmap,
							contentDescription = null,
							modifier = Modifier.fillMaxSize()
						)
					}

					Row(
						verticalAlignment = Alignment.CenterVertically,
						horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp4)
					) {
						Box(
							modifier = Modifier
								.size(SeDimen.Dp4)
								.clip(CircleShape)
								.background(Color(0xFF38BDF8))
						)
						Text(
							text = "KODET",
							style = typography.labelSmall.copy(
								fontSize = (8f * scale).sp,
								fontWeight = FontWeight.Bold,
								letterSpacing = 1.4.sp
							),
							color = Color.White.copy(alpha = 0.52f)
						)
					}
				}
			}
		}
	}
}

@Composable
private fun VCardAmbientDecoration(modifier: Modifier = Modifier) {
	Canvas(modifier = modifier) {
		// Soft Sky Blue ambient glow top-right
		drawCircle(
			brush = Brush.radialGradient(
				colors = listOf(
					Color(0xFF38BDF8).copy(alpha = 0.18f),
					Color.Transparent
				),
				center = Offset(size.width * 0.92f, size.height * 0.08f),
				radius = size.width * 0.52f
			),
			radius = size.width * 0.52f,
			center = Offset(size.width * 0.92f, size.height * 0.08f)
		)

		// Soft Indigo ambient glow bottom-left
		drawCircle(
			brush = Brush.radialGradient(
				colors = listOf(
					Color(0xFF6366F1).copy(alpha = 0.12f),
					Color.Transparent
				),
				center = Offset(size.width * 0.08f, size.height * 0.95f),
				radius = size.width * 0.45f
			),
			radius = size.width * 0.45f,
			center = Offset(size.width * 0.08f, size.height * 0.95f)
		)

		// Subtle geometric concentric rings top-right
		val arcCenter = Offset(size.width * 0.96f, size.height * 0.04f)
		drawCircle(
			color = Color(0xFF38BDF8).copy(alpha = 0.14f),
			radius = size.width * 0.22f,
			center = arcCenter,
			style = Stroke(width = 1.5.dp.toPx())
		)
		drawCircle(
			color = Color.White.copy(alpha = 0.07f),
			radius = size.width * 0.34f,
			center = arcCenter,
			style = Stroke(width = 1.dp.toPx())
		)
	}
}

@Composable
private fun ContactItem(
	icon: ImageVector,
	text: String,
	maxLines: Int,
	scale: Float
) {
	Row(
		verticalAlignment = Alignment.Top,
		horizontalArrangement = Arrangement.spacedBy((7f * scale).dp)
	) {
		Box(
			modifier = Modifier
				.padding(top = SeDimen.Dp1)
				.size((18f * scale).dp)
				.clip(RoundedCornerShape((5f * scale).dp))
				.background(Color(0xFF38BDF8).copy(alpha = 0.14f)),
			contentAlignment = Alignment.Center
		) {
			Icon(
				imageVector = icon,
				contentDescription = null,
				tint = Color(0xFF38BDF8),
				modifier = Modifier.size((11f * scale).dp)
			)
		}

		Text(
			text = text,
			style = typography.labelSmall.copy(
				fontSize = (11f * scale).sp,
				lineHeight = (14.5f * scale).sp,
				fontWeight = FontWeight.Medium
			),
			color = Color(0xFFE2E8F0),
			maxLines = maxLines,
			overflow = TextOverflow.Ellipsis,
			modifier = Modifier.weight(Float.ONE)
		)
	}
}

@Composable
private fun ButtonSegmented(
	onSave: () -> Unit,
	onShare: () -> Unit
) {
	Row(
		modifier = Modifier.fillMaxWidth(),
		horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp12)
	) {
		// KolaaActionButton soft-emerald style for Save
		Button(
			onClick = onSave,
			modifier = Modifier
				.weight(Float.ONE)
				.height(SeDimen.Dp44),
			colors = ButtonDefaults.buttonColors(
				containerColor = colorScheme.tertiaryContainer,
				contentColor = colorScheme.onTertiaryContainer
			),
			border = BorderStroke(
				width = SeDimen.Dp1,
				color = colorScheme.tertiary.copy(alpha = 0.28f)
			),
			shape = RoundedCornerShape(SeDimen.Dp12),
			elevation = ButtonDefaults.buttonElevation(defaultElevation = SeDimen.Dp0)
		) {
			Icon(
				imageVector = Icons.Default.Save,
				contentDescription = null,
				modifier = Modifier.size(SeDimen.Dp18)
			)
			Spacer(Modifier.width(SeDimen.Dp8))
			Text(
				text = "Simpan",
				style = typography.labelLarge
			)
		}

		// KolaaActionButton solid Sky Blue style for Share
		Button(
			onClick = onShare,
			modifier = Modifier
				.weight(Float.ONE)
				.height(SeDimen.Dp44),
			colors = ButtonDefaults.buttonColors(
				containerColor = colorScheme.primary,
				contentColor = Color.White
			),
			shape = RoundedCornerShape(SeDimen.Dp12),
			elevation = ButtonDefaults.buttonElevation(defaultElevation = SeDimen.Dp0)
		) {
			Icon(
				imageVector = Icons.Default.Share,
				contentDescription = null,
				modifier = Modifier.size(SeDimen.Dp18)
			)
			Spacer(Modifier.width(SeDimen.Dp8))
			Text(
				text = "Bagikan",
				style = typography.labelLarge
			)
		}
	}
}
