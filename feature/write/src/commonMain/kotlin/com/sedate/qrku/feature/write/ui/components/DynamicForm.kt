package com.sedate.qrku.feature.write.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import com.sedate.qrku.core.common.constants.SeConst.EMPTY
import com.sedate.qrku.core.ui.material.dropdown.SeDropdown
import com.sedate.qrku.core.ui.utils.SeDimen
import com.sedate.qrku.feature.write.data.FormPart
import com.sedate.qrku.feature.write.viewmodel.FormState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DynamicForm(
    formState: FormState,
    fields: List<FormPart>,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(top = SeDimen.Dp16)
            .imePadding(),
        verticalArrangement = Arrangement.spacedBy(SeDimen.Dp14)
    ) {
        fields.forEach { field ->
            when (field) {
                is FormPart.TextField -> {
                    InputTextField(
                        state = formState,
                        field = field
                    )
                }

                is FormPart.Dropdown -> {
                    InputDropdown(
                        state = formState,
                        field = field
                    )
                }

                is FormPart.DateTimeField -> {
                    DateTimeField(
                        label = field.label,
                        value = formState.values[field.key] as? String ?: String.EMPTY,
                        onValueChange = {
                            formState.touched[field.key] = true
                        },
                        onDisplayChange = {
                            formState.values[field.key] = it
                        }
                    )
                }

                is FormPart.Checkbox -> {
                    InputCheckbox(
                        state = formState,
                        field = field
                    )
                }
            }
        }
    }
}

@Composable
private fun InputTextField(
    state: FormState,
    field: FormPart.TextField
) {
    val formValue = state.values[field.key] as? String ?: String.EMPTY
    val errorDesc = state.errors[field.key]
    val isTouched = state.touched[field.key] == true
    val showError = isTouched && errorDesc != null
    val protocol = state.values["protocol"] as? String ?: "https://"

    Column {
        OutlinedTextField(
            value = formValue,
            onValueChange = { input ->
                val cleanInput = input
                    .removePrefix("http://")
                    .removePrefix("https://")

                val newValue = field.maxLength?.let {
                    cleanInput.take(it)
                } ?: cleanInput

                state.values[field.key] = newValue
                state.touched[field.key] = true

                state.errors[field.key] =
                    if (isTouched) field.validator(newValue) else null
            },
            label = { Text(field.label) },
            minLines = field.minLines,
            maxLines = field.maxLines,
            prefix = {
                if (field.key == "url") Text(
                    protocol,
                    color = colorScheme.onSurfaceVariant
                )
            },
            isError = showError,
            shape = RoundedCornerShape(SeDimen.Dp12),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colorScheme.surface,
                unfocusedContainerColor = colorScheme.surface,
                focusedBorderColor = colorScheme.primary,
                unfocusedBorderColor = colorScheme.outlineVariant,
                focusedLabelColor = colorScheme.primary,
                unfocusedLabelColor = colorScheme.onSurfaceVariant,
                cursorColor = colorScheme.primary
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = field.keyboardType
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(SeDimen.Dp4))

        if (showError || field.maxLength != null)
            HelperForm(
                field = field,
                formValue = formValue,
                errorDesc = errorDesc.orEmpty(),
                showError = showError
            )
    }
}

@Composable
private fun InputDropdown(
    state: FormState,
    field: FormPart.Dropdown
) {
    val value = state.values[field.key] as? String ?: String.EMPTY
    var expanded by remember { mutableStateOf(false) }
    val shape = RoundedCornerShape(SeDimen.Dp12)

    Column {
        Text(
            text = field.label,
            style = typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(SeDimen.Dp6))

        Box {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .background(colorScheme.surface)
                    .border(
                        width = SeDimen.Dp1,
                        color = colorScheme.outlineVariant,
                        shape = shape
                    )
                    .clickable { expanded = true }
                    .padding(
                        horizontal = SeDimen.Dp16,
                        vertical = SeDimen.Dp14
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = value.ifEmpty { "Select ${field.label}" },
                    style = typography.bodyLarge,
                    color = if (value.isEmpty())
                        colorScheme.onSurfaceVariant
                    else
                        colorScheme.onSurface
                )

                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = colorScheme.onSurfaceVariant
                )
            }

            SeDropdown(
                expanded = expanded,
                onDismiss = { expanded = false },
                options = field.options,
                selected = state.values[field.key] as? String,
                onSelect = {
                    state.values[field.key] = it
                }
            )
        }
    }
}

@Composable
private fun InputCheckbox(
    state: FormState,
    field: FormPart.Checkbox
) {
    val checked = state.values[field.key] as? Boolean ?: false

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = {
                state.values[field.key] = it
            },
            colors = CheckboxDefaults.colors(
                checkedColor = colorScheme.primary,
                uncheckedColor = colorScheme.onSurfaceVariant
            )
        )

        Spacer(Modifier.width(SeDimen.Dp8))

        Text(
            text = field.label,
            style = typography.bodyLarge,
            color = colorScheme.onSurface
        )
    }

    val error = state.errors[field.key]

    if (error != null) {
        Text(
            text = error,
            color = colorScheme.error,
            style = typography.bodySmall
        )
    }
}

@Composable
private fun HelperForm(
    field: FormPart.TextField,
    formValue: String,
    errorDesc: String,
    showError: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        val helperText = when {
            showError -> errorDesc
            formValue.isEmpty() -> field.description.orEmpty()
            else -> String.EMPTY
        }

        Text(
            text = helperText,
            color = when {
                showError -> colorScheme.error
                else -> colorScheme.onSurfaceVariant
            },
            style = typography.bodySmall
        )

        field.maxLength?.let { max ->
            Text(
                text = "${formValue.length} / $max",
                style = typography.bodySmall,
                color = when {
                    showError -> colorScheme.error
                    formValue.length == max -> colorScheme.primary
                    else -> colorScheme.onSurfaceVariant
                }
            )
        }
    }
}
