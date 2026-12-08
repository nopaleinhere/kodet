package com.sedate.qrku.feature.overview.ui.components

import android.content.ClipData
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.toClipEntry
import androidx.compose.ui.text.style.TextDecoration
import com.sedate.qrku.core.common.constants.SeConst.TEN
import com.sedate.qrku.core.common.utils.formatCalendar
import com.sedate.qrku.core.common.utils.formatContact
import com.sedate.qrku.core.common.utils.formatEmail
import com.sedate.qrku.core.common.utils.formatPhone
import com.sedate.qrku.core.common.utils.formatPlayStore
import com.sedate.qrku.core.common.utils.formatSms
import com.sedate.qrku.core.common.utils.formatVCard
import com.sedate.qrku.core.common.utils.formatWifi
import com.sedate.qrku.core.common.utils.isValidUrl
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.feature.overview.viewmodel.QrCaptureViewModel
import com.sedate.qrku.resources.Res
import com.sedate.qrku.resources.copy_label
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun ResultDescription(
	input: String,
	type: String,
	viewModel: QrCaptureViewModel = koinViewModel()
) = with(viewModel) {
	val localClipboard = LocalClipboard.current
	val scope = rememberCoroutineScope()
	val scrollState = rememberScrollState()
	val clipData = ClipData.newPlainText(
		stringResource(Res.string.copy_label),
		input
	)
	val uriHandler = LocalUriHandler.current
	val settingsData by settingsData.collectAsState()
	val formatted = remember(
		input,
		type
	) {
		formatByType(
			type,
			input
		)
	}

	val cardShape = RoundedCornerShape(SeDimen.Dp16)
	val copyPillShape = RoundedCornerShape(SeDimen.Dp10)

	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(top = SeDimen.Dp16)
			.clip(cardShape)
			.background(colorScheme.surface)
			.border(
				width = SeDimen.Dp1,
				color = colorScheme.outlineVariant,
				shape = cardShape
			)
			.padding(SeDimen.Dp16)
	) {
		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			Text(
				text = "Konten",
				style = typography.labelLarge,
				color = colorScheme.onSurfaceVariant
			)

			// Kolaa soft-primary Copy pill button
			Row(
				modifier = Modifier
					.clip(copyPillShape)
					.background(colorScheme.primaryContainer)
					.border(
						width = SeDimen.Dp1,
						color = colorScheme.primary.copy(alpha = 0.24f),
						shape = copyPillShape
					)
					.clickable {
						scope.launch { localClipboard.setClipEntry(clipData.toClipEntry()) }
					}
					.padding(
						horizontal = SeDimen.Dp12,
						vertical = SeDimen.Dp6
					),
				verticalAlignment = Alignment.CenterVertically
			) {
				Icon(
					imageVector = Icons.Default.ContentCopy,
					contentDescription = null,
					tint = colorScheme.onPrimaryContainer,
					modifier = Modifier.size(SeDimen.Dp16)
				)
				Spacer(Modifier.width(SeDimen.Dp6))
				Text(
					text = "Salin",
					style = typography.labelMedium,
					color = colorScheme.onPrimaryContainer
				)
			}
		}

		Spacer(Modifier.height(SeDimen.Dp12))

		Box(
			modifier = Modifier
				.fillMaxWidth()
				.heightIn(
					max = with(LocalDensity.current) {
						(typography.bodyLarge.lineHeight * Int.TEN).toDp()
					}
				)
				.verticalScroll(scrollState)
		) {
			if (input.isValidUrl()) {
				Text(
					text = formatted,
					style = typography.bodyLarge.copy(
						color = colorScheme.primary,
						textDecoration = TextDecoration.Underline
					),
					modifier = Modifier.clickable {
						if (settingsData.isConfirmBeforeOpenEnabled) {
							showConfirmDialog(input)
						} else {
							uriHandler.openUri(input)
						}
					}
				)
			} else {
				Text(
					text = formatted,
					style = typography.bodyLarge,
					color = colorScheme.onSurface
				)
			}
		}
	}
}

private fun formatByType(
	type: String,
	raw: String
): String {
	return when (type) {
		"Contact" -> formatContact(raw)
		"Phone" -> formatPhone(raw)
		"Email" -> formatEmail(raw)
		"Sms" -> formatSms(raw)
		"Url" -> raw
		"Wifi" -> formatWifi(raw)
		"Calendar" -> formatCalendar(raw)
		"Virtual Card" -> formatVCard(raw)
		"Play Store" -> formatPlayStore(raw)
		"Product" -> raw
		else -> raw
	}
}
