package br.com.mendo.parkin_app.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.mendo.parkin_app.R
import br.com.mendo.parkin_app.ui.components.ButtonPrimary

data class CarPlateInputConfig(
    val title: String = "Placa do carro:",
    val placeholder: String = "AAA-0000",
    val primaryButton: ButtonConfig,
    val secondaryButton: ButtonConfig? = null,
    val validationMode: ValidationMode = ValidationMode.REGISTERED_PLATES,
    val registeredPlates: List<String> = emptyList(),
    val warningMessage: String = ""
)

data class ButtonConfig(
    val text: String,
    val onClick: (String) -> Unit,
    val enabledCondition: (String, Boolean) -> Boolean = { plate, isComplete -> isComplete }
)

enum class ValidationMode {
    REGISTERED_PLATES,
    UNREGISTERED_PLATES,
    NO_VALIDATION
}

@Preview
@Composable
fun HomeCarPlateInputPreview() {
    val config = CarPlateInputConfig(
        title = "Placa do carro:",
        placeholder = "AAA-0000",
        primaryButton = ButtonConfig(
            text = "Registrar",
            onClick = { plate -> }
        ),
        secondaryButton = ButtonConfig(
            text = "Saída",
            onClick = { plate -> },
            enabledCondition = { plate, isComplete -> plate.isEmpty() }
        ),
        validationMode = ValidationMode.REGISTERED_PLATES,
        registeredPlates = listOf("ABC-1234", "XYZ-9876", "DEF-5678"),
        warningMessage = "Essa placa já foi registrada"
    )

    HomeCarPlateInput(
        config = config,
        isLoading = false
    )
}


@Composable
fun HomeCarPlateInput(
    config: CarPlateInputConfig,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    plateTexts: String = "",
    onPlateTextChange: (String) -> Unit = {},
    onLoadingComplete: () -> Unit = {}
) {
    val plateText = remember { mutableStateOf("") }
    val showWarning = remember { mutableStateOf(false) }

    LaunchedEffect(plateTexts) {
        plateText.value = plateTexts
    }

    val isPlateComplete = plateText.value.length == 8 && plateText.value.contains("-")
    val isPlateRegistered = config.registeredPlates.contains(plateText.value)

    val (shouldShowWarning, warningText) = when (config.validationMode) {
        ValidationMode.REGISTERED_PLATES -> {
            val show = isPlateRegistered && plateText.value.isNotEmpty()
            show to (config.warningMessage.ifEmpty { "Essa placa já foi registrada" })
        }
        ValidationMode.UNREGISTERED_PLATES -> {
            val show = !isPlateRegistered && plateText.value.isNotEmpty() && isPlateComplete
            show to (config.warningMessage.ifEmpty { "Essa placa não foi registrada" })
        }
        ValidationMode.NO_VALIDATION -> false to ""
    }

    val isPrimaryEnabled = config.primaryButton.enabledCondition(plateText.value, isPlateComplete) && !shouldShowWarning

    if (isLoading) {
        HomeLoading(
            onRegistrationComplete = {
                plateText.value = ""
                onPlateTextChange("")
                showWarning.value = false
                onLoadingComplete()
            }
        )
    } else {
        Column(modifier.fillMaxWidth().background(Color.White)) {
            Text(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                text = config.title,
                color = colorResource(id = R.color.text_grey),
                fontSize = 16.sp,
                fontFamily = FontFamily(Font(R.font.inter_medium_500)),
            )

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                value = plateText.value,
                onValueChange = { input ->
                    if (input.length < plateText.value.length && input.contains("-")) {
                        plateText.value = input.uppercase()
                        return@OutlinedTextField
                    }

                    val cleaned = input.filter { it.isLetterOrDigit() }
                    val limited = cleaned.take(7)
                    val formatted = when {
                        limited.length <= 3 -> limited
                        limited.length > 3 -> "${limited.substring(0, 3)}-${limited.substring(3)}"
                        else -> limited
                    }

                    plateText.value = formatted.uppercase()

                    if (showWarning.value) {
                        showWarning.value = false
                    }
                },
                placeholder = { Text(config.placeholder) },
                maxLines = 1,
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = colorResource(id = R.color.black),
                    focusedBorderColor = if (shouldShowWarning) colorResource(id = R.color.red) else colorResource(id = R.color.white),
                    unfocusedBorderColor = if (shouldShowWarning) colorResource(id = R.color.red) else colorResource(id = R.color.text_grey),
                ),
                keyboardOptions = KeyboardOptions.Default.copy(
                    capitalization = KeyboardCapitalization.Characters
                )
            )

            if (shouldShowWarning) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = warningText,
                    color = colorResource(id = R.color.red),
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.inter_medium_500))
                )
            }

            ButtonPrimary(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(
                        if (isPrimaryEnabled) colorResource(id = R.color.green)
                        else colorResource(id = R.color.text_grey)
                    ),
                text = config.primaryButton.text,
                onClick = {
                    if (shouldShowWarning) {
                        showWarning.value = true
                    } else {
                        config.primaryButton.onClick(plateText.value)
                    }
                }
            )

            config.secondaryButton?.let { secondaryButton ->
                val isSecondaryEnabled = secondaryButton.enabledCondition(plateText.value, isPlateComplete)

                ButtonPrimary(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .background(
                            if (isSecondaryEnabled) colorResource(id = R.color.purple_500)
                            else colorResource(id = R.color.text_grey)
                        ),
                    text = secondaryButton.text,
                    onClick = { secondaryButton.onClick(plateText.value) }
                )

                Spacer(Modifier.size(16.dp))
            }

            Spacer(Modifier.size(30.dp))
        }
    }
}