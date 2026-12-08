package com.sedate.qrku.feature.history.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.model.BarcodeHistory
import com.sedate.qrku.core.ui.utils.SeDimen

internal fun LazyListScope.historyList(
	historyData: Map<String, List<BarcodeHistory>>,
	selectedIds: Set<Long>,
	content: @Composable (Boolean, BarcodeHistory) -> Unit
) = with(this) {
	historyData.forEach { (date, items) ->
		item(key = date) {
			// Exact Kotolog HistoryScreen pattern: one .Card per date group
			Card(
				modifier = Modifier.fillMaxWidth(),
				shape = RoundedCornerShape(SeDimen.Dp16),
				colors = CardDefaults.cardColors(
					containerColor = colorScheme.surface
				),
				border = BorderStroke(
					width = SeDimen.Dp1,
					color = colorScheme.outlineVariant
				),
				elevation = CardDefaults.cardElevation(SeDimen.Dp0)
			) {
				Column(
					modifier = Modifier.fillMaxWidth()
				) {
					Row(
						modifier = Modifier
							.fillMaxWidth()
							.padding(
								horizontal = SeDimen.Dp16,
								vertical = SeDimen.Dp12
							),
						horizontalArrangement = Arrangement.SpaceBetween,
						verticalAlignment = Alignment.CenterVertically
					) {
						Text(
							text = date,
							style = typography.titleMedium.copy(
								fontSize = 15.sp,
								fontWeight = FontWeight.Bold
							),
							color = colorScheme.onSurface
						)
						Text(
							text = "${items.size} item",
							style = typography.labelMedium.copy(
								fontSize = 12.5.sp,
								fontWeight = FontWeight.SemiBold
							),
							color = colorScheme.primary
						)
					}

					HorizontalDivider(
						thickness = SeDimen.Dp1,
						color = colorScheme.outlineVariant
					)

					items.forEachIndexed { index, history ->
						if (index > 0) {
							HorizontalDivider(
								thickness = SeDimen.Dp1,
								color = colorScheme.outlineVariant
							)
						}
						val selected = history.id in selectedIds
						content.invoke(selected, history)
					}
				}
			}
		}
	}
}
