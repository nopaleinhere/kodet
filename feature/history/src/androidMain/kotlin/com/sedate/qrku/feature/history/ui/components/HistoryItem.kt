package com.sedate.qrku.feature.history.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.common.constants.SeConst.ONE
import com.sedate.qrku.core.model.BarcodeHistory
import com.sedate.qrku.core.ui.theme.KodetColors
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.core.ui.utils.combinedSafeClickable
import com.sedate.qrku.feature.history.data.HistoryMapper
import com.sedate.qrku.feature.history.viewmodel.HistoryViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
internal fun HistoryItem(
    history: BarcodeHistory,
    selected: Boolean,
    selectionMode: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    viewModel: HistoryViewModel = koinViewModel()
) = with(viewModel) {
    val ui = HistoryMapper.map(history)

    // Kotolog .LogRow inside date group .Card
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(SeDimen.Dp10))
            .background(
                if (selected) colorScheme.primary.copy(alpha = 0.16f)
                else Color.Transparent
            )
            .combinedSafeClickable(
                onClick = onClick,
                onLongClick = onLongClick
            )
            .padding(
                vertical = SeDimen.Dp10,
                horizontal = SeDimen.Dp4
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (selectionMode) {
            Checkbox(
                checked = selected,
                onCheckedChange = null,
                colors = CheckboxDefaults.colors(
                    checkedColor = colorScheme.primary,
                    uncheckedColor = colorScheme.onSurfaceVariant
                )
            )
            Spacer(Modifier.width(SeDimen.Dp8))
        } else {
            ui.icon.toDrawable()?.let {
                Box(
                    modifier = Modifier
                        .size(SeDimen.Dp40)
                        .clip(RoundedCornerShape(SeDimen.Dp10))
                        .background(KodetColors.PrimaryLight),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painterResource(it),
                        contentDescription = null,
                        modifier = Modifier.size(SeDimen.Dp22)
                    )
                }
            }
        }

        Spacer(Modifier.width(SeDimen.Dp12))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = ui.title,
                style = typography.bodyLarge.copy(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = colorScheme.onSurface,
                maxLines = Int.ONE,
                overflow = TextOverflow.Ellipsis
            )

            if (ui.subtitle.isNotBlank()) {
                Spacer(Modifier.height(SeDimen.Dp2))
                Text(
                    text = ui.subtitle,
                    style = typography.bodySmall.copy(fontSize = 12.sp),
                    color = colorScheme.onSurfaceVariant,
                    maxLines = Int.ONE,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.height(SeDimen.Dp4))

            Text(
                text = "${history.contentType} · ${history.actionType} · ${history.format}",
                style = typography.labelSmall.copy(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = colorScheme.primary,
                maxLines = Int.ONE,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
