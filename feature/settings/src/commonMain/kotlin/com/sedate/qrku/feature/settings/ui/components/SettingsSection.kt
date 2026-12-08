package com.sedate.qrku.feature.settings.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.ui.utils.SeDimen

@Composable
fun SettingsSection(
	title: String,
	content: @Composable ColumnScope.() -> Unit
) {
	// Exact Kotolog .Card with .SectionTitle inside the top of the card
	Card(
		modifier = Modifier
			.fillMaxWidth()
			.padding(horizontal = SeDimen.Dp16),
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
			modifier = Modifier
				.fillMaxWidth()
				.padding(SeDimen.Dp16)
		) {
			Text(
				text = title,
				style = typography.titleMedium.copy(
					fontSize = 16.sp,
					fontWeight = FontWeight.Bold
				),
				color = colorScheme.onSurface
			)
			Spacer(Modifier.height(SeDimen.Dp4))
			content()
		}
	}
}
