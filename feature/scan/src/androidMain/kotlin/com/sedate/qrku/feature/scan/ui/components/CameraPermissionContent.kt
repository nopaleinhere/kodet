package com.sedate.qrku.feature.scan.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.sedate.qrku.core.ui.material.button.SeButton
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.resources.Res
import com.sedate.qrku.resources.camera_img
import org.jetbrains.compose.resources.painterResource

@Composable
fun CameraPermissionContent(
    onRequest: () -> Unit,
    onOpenSettings: () -> Unit,
    permanentlyDenied: Boolean,
    modifier: Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = SeDimen.Dp16),
        shape = RoundedCornerShape(SeDimen.Dp16),
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surface
        ),
        border = BorderStroke(SeDimen.Dp1, colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(SeDimen.Dp0)
    ) {
        Column(
            modifier = Modifier.padding(SeDimen.Dp18),
            verticalArrangement = Arrangement.spacedBy(SeDimen.Dp16)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(SeDimen.Dp14)
            ) {
                Box(
                    modifier = Modifier
                        .size(SeDimen.Dp80)
                        .clip(RoundedCornerShape(SeDimen.Dp14))
                        .background(colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painterResource(Res.drawable.camera_img),
                        contentDescription = null,
                        modifier = Modifier.size(SeDimen.Dp56)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Enable Permission to Continue",
                        style = typography.titleMedium,
                        color = colorScheme.onSurface
                    )
                    Spacer(Modifier.height(SeDimen.Dp6))
                    Text(
                        text = "This feature won’t work without the required permission. You can enable it in your app settings.",
                        style = typography.bodyMedium,
                        color = colorScheme.onSurfaceVariant
                    )
                }
            }
            SeButton(
                text = if (permanentlyDenied.not()) "Allow Permission" else "Open Settings",
                onClick = {
                    if (permanentlyDenied.not()) {
                        onRequest()
                    } else {
                        onOpenSettings()
                    }
                }
            )
        }
    }
}
