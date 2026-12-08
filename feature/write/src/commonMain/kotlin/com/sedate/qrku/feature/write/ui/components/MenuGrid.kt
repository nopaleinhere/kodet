package com.sedate.qrku.feature.write.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.sedate.qrku.core.common.constants.SeConst.THREE
import com.sedate.qrku.core.ui.navigation.Navigator
import com.sedate.qrku.core.ui.navigation.WriteRoute
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.feature.write.data.GenerateType
import com.sedate.qrku.feature.write.viewmodel.WriteViewModel
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MenuGrid(
	navigator: Navigator,
	items: List<GenerateType>,
	viewModel: WriteViewModel = koinViewModel()
) = with(viewModel) {
	LazyVerticalGrid(
		columns = GridCells.Fixed(Int.THREE),
		modifier = Modifier.fillMaxWidth(),
		horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp12),
		verticalArrangement = Arrangement.spacedBy(SeDimen.Dp12),
		contentPadding = PaddingValues(
			top = SeDimen.Dp4,
			bottom = SeDimen.Dp24
		)
	) {
		items(items) { item ->
			MenuItem(
				item = item,
				icon = item.iconKey.toDrawable(),
				onClick = {
					navigator.navigate(
						WriteRoute.Generate(
							type = item.support.contentType,
							support = item.support
						)
					)
				}
			)
		}
	}
}

@Composable
private fun MenuItem(
	item: GenerateType,
	icon: DrawableResource?,
	onClick: () -> Unit = {},
) {
	val cardShape = RoundedCornerShape(SeDimen.Dp16)

	Column(
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center,
		modifier = Modifier
			.fillMaxWidth()
			.clip(cardShape)
			.background(colorScheme.surface)
			.border(
				width = SeDimen.Dp1,
				color = colorScheme.outlineVariant,
				shape = cardShape
			)
			.clickable { onClick() }
			.padding(
				horizontal = SeDimen.Dp8,
				vertical = SeDimen.Dp16
			)
	) {
		Box(
			modifier = Modifier
				.size(SeDimen.Dp46)
				.clip(RoundedCornerShape(SeDimen.Dp12))
				.background(com.sedate.qrku.core.ui.theme.KodetColors.PrimaryLight),
			contentAlignment = Alignment.Center
		) {
			icon?.let {
				Image(
					painterResource(it),
					contentDescription = item.support.text,
					modifier = Modifier.size(SeDimen.Dp26),
				)
			}
		}

		Spacer(modifier = Modifier.height(SeDimen.Dp10))

		Text(
			text = item.support.text,
			style = typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
			color = colorScheme.onSurface,
			textAlign = TextAlign.Center,
			maxLines = 1,
			overflow = TextOverflow.Ellipsis
		)
	}
}
