package com.sedate.qrku.feature.history.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.SelectAll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import com.sedate.qrku.core.ui.material.appbar.AppBarState
import com.sedate.qrku.core.ui.material.appbar.AppBarType
import com.sedate.qrku.core.ui.material.appbar.SeAppBar
import com.sedate.qrku.core.ui.utils.SeDimen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SelectionTopBar(
	selectedCount: Int,
	isSelectionMode: Boolean,
	onSelectAll: () -> Unit,
	onDelete: () -> Unit,
	onClose: () -> Unit
) {
	if (isSelectionMode) {
		Column {
			TopAppBar(
				title = {
					Text(
						text = "$selectedCount selected",
						style = typography.titleMedium,
						color = colorScheme.primary
					)
				},
				navigationIcon = {
					IconButton(onClick = onClose) {
						Icon(
							Icons.Default.Close,
							contentDescription = null,
							tint = colorScheme.onBackground
						)
					}
				},
				actions = {
					IconButton(onClick = onSelectAll) {
						Icon(
							Icons.Default.SelectAll,
							contentDescription = null,
							tint = colorScheme.primary
						)
					}
					IconButton(onClick = onDelete) {
						Icon(
							Icons.Default.Delete,
							contentDescription = null,
							tint = colorScheme.error
						)
					}
				},
				colors = TopAppBarDefaults.topAppBarColors(
					containerColor = colorScheme.background
				)
			)
			HorizontalDivider(
				thickness = SeDimen.Dp1,
				color = colorScheme.outlineVariant
			)
		}
	} else {
		SeAppBar(
			AppBarState(
				"Riwayat",
				AppBarType.TOP_LEVEL
			)
		)
	}
}
