package com.sedate.qrku.feature.settings.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sedate.qrku.core.model.SeTheme
import com.sedate.qrku.core.model.SettingsData
import com.sedate.qrku.core.ui.base.BaseUi
import com.sedate.qrku.core.ui.material.appbar.AppBarState
import com.sedate.qrku.core.ui.material.appbar.AppBarType
import com.sedate.qrku.core.ui.material.appbar.SeAppBar
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.feature.settings.ui.components.SettingsClickableItem
import com.sedate.qrku.feature.settings.ui.components.SettingsSection
import com.sedate.qrku.feature.settings.ui.components.SettingsSwitchItem
import com.sedate.qrku.feature.settings.viewmodel.SettingsViewModel
import com.sedate.qrku.resources.Res
import com.sedate.qrku.resources.open_link_ic
import com.sedate.qrku.resources.verif_link_ic
import com.sedate.qrku.resources.vibrate_ic
import com.sedate.qrku.resources.volume_ic
import org.jetbrains.compose.resources.painterResource

@Composable
fun SettingsView(
	contentPadding: PaddingValues,
	settingsData: SettingsData,
	viewModel: SettingsViewModel
) = with(viewModel) {
	val currentTheme by selectedTheme.collectAsState()

	BaseUi(
		backgroundColor = colorScheme.background,
		appBar = {
			SeAppBar(
				state = AppBarState(
					title = "Pengaturan",
					type = AppBarType.TOP_LEVEL
				),
			)
		},
		content = {
			LazyColumn(
				modifier = Modifier
					.fillMaxSize()
					.padding(bottom = contentPadding.calculateBottomPadding()),
				contentPadding = PaddingValues(
					top = SeDimen.Dp16,
					bottom = SeDimen.Dp28
				),
				verticalArrangement = Arrangement.spacedBy(SeDimen.Dp14)
			) {
				item {
					SettingsSection(title = "Pengaturan Pindai") {
						SettingsSwitchItem(
							title = "Suara Bip",
							subtitle = "Bunyikan nada singkat saat QR berhasil terbaca",
							icon = painterResource(Res.drawable.volume_ic),
							checked = settingsData.isBeepEnabled,
							onCheckedChange = { toggleBeep(it) }
						)

						SettingsSwitchItem(
							title = "Getar",
							subtitle = "Berikan umpan balik getar saat memindai",
							icon = painterResource(Res.drawable.vibrate_ic),
							checked = settingsData.isVibrateEnabled,
							onCheckedChange = { toggleVibrate(it) }
						)

						SettingsSwitchItem(
							title = "Buka Tautan Otomatis",
							subtitle = "Langsung buka URL yang dipindai di browser",
							icon = painterResource(Res.drawable.open_link_ic),
							checked = settingsData.isAutoOpenEnabled,
							onCheckedChange = { toggleAutoOpen(it) }
						)

						SettingsSwitchItem(
							title = "Konfirmasi Sebelum Buka",
							subtitle = "Tampilkan dialog konfirmasi sebelum membuka tautan",
							icon = painterResource(Res.drawable.verif_link_ic),
							checked = settingsData.isConfirmBeforeOpenEnabled,
							onCheckedChange = { toggleConfirmBeforeOpen(it) }
						)
					}
				}

				item {
					SettingsSection(title = "Tampilan & Aplikasi") {
						// Kotolog SoftSegment Theme selector (Dark | Light | Sistem)
						Column(
							modifier = Modifier
								.fillMaxWidth()
								.padding(top = SeDimen.Dp12)
						) {
							HorizontalDivider(
								thickness = SeDimen.Dp1,
								color = colorScheme.outlineVariant
							)
							Spacer(Modifier.height(SeDimen.Dp12))

							Text(
								text = "Tema",
								style = typography.bodyLarge.copy(
									fontSize = 14.sp,
									fontWeight = FontWeight.SemiBold
								),
								color = colorScheme.onSurface
							)
							Spacer(Modifier.height(SeDimen.Dp2))
							Text(
								text = "Nuansa warna tampilan aplikasi",
								style = typography.bodySmall.copy(fontSize = 12.sp),
								color = colorScheme.onSurfaceVariant
							)
							Spacer(Modifier.height(SeDimen.Dp10))

							val themeOptions = listOf(
								SeTheme.DARK to "Dark",
								SeTheme.LIGHT to "Light",
								SeTheme.SYSTEM to "Sistem"
							)
							val trackShape = RoundedCornerShape(SeDimen.Dp12)
							Row(
								modifier = Modifier
									.fillMaxWidth()
									.clip(trackShape)
									.background(colorScheme.surfaceVariant)
									.border(
										width = SeDimen.Dp1,
										color = colorScheme.outlineVariant,
										shape = trackShape
									)
									.padding(SeDimen.Dp4)
							) {
								themeOptions.forEach { (theme, label) ->
									val selected = currentTheme == theme
									val itemShape = RoundedCornerShape(SeDimen.Dp9)
									Box(
										modifier = Modifier
											.weight(1f)
											.height(SeDimen.Dp34)
											.clip(itemShape)
											.background(
												if (selected) colorScheme.surface else Color.Transparent
											)
											.clickable { setTheme(theme) },
										contentAlignment = Alignment.Center
									) {
										Text(
											text = label,
											style = typography.labelMedium.copy(
												fontSize = 13.sp,
												fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
											),
											color = if (selected) colorScheme.primary else colorScheme.onSurfaceVariant
										)
									}
								}
							}
						}

						SettingsClickableItem(
							title = "Kebijakan Privasi",
							subtitle = "Lihat ketentuan privasi penggunaan aplikasi",
							onClick = { openPrivacyPolicy() }
						)

						SettingsClickableItem(
							title = "Hubungi Pengembang",
							subtitle = "Kirim masukan atau laporkan kendala",
							onClick = { contactDeveloper() }
						)

						SettingsClickableItem(
							title = "Beri Rating Aplikasi",
							subtitle = "Dukung pengembangan Kodet",
							onClick = { rateApp() }
						)
					}
				}

				// Kotolog / Kolaa unified brand watermark footer
				item {
					Column(
						modifier = Modifier
							.fillMaxWidth()
							.padding(
								top = SeDimen.Dp22,
								bottom = SeDimen.Dp8,
								start = SeDimen.Dp16,
								end = SeDimen.Dp16
							),
						horizontalAlignment = Alignment.CenterHorizontally
					) {
						Text(
							text = "Kodet",
							style = typography.titleSmall.copy(
								fontSize = 14.sp,
								fontWeight = FontWeight.Bold,
								letterSpacing = 0.8.sp
							),
							color = colorScheme.onSurfaceVariant.copy(alpha = 0.72f)
						)
						Spacer(Modifier.height(SeDimen.Dp4))
						Text(
							text = "Pembaca & Pembuat QR Cepat",
							style = typography.bodySmall.copy(
								fontSize = 11.sp
							),
							color = colorScheme.onSurfaceVariant.copy(alpha = 0.56f)
						)
						Spacer(Modifier.height(SeDimen.Dp2))
						Text(
							text = "Versi ${settingsData.appVersion}",
							style = typography.labelSmall.copy(
								fontSize = 11.sp,
								fontWeight = FontWeight.SemiBold
							),
							color = colorScheme.onSurfaceVariant.copy(alpha = 0.50f)
						)
					}
				}
			}
		}
	)
}
