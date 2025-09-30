package br.com.mendo.parkin_app.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.mendo.parkin_app.ui.viewmodels.HomeViewModel

@Preview
@Composable
fun HomeCarPlatePreview() {
    HomeCarPlateEntry()
}

@Composable
fun HomeCarPlateEntry(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val activeVehicles by viewModel.activeVehicles.collectAsState()

    val isLoading = remember { mutableStateOf(false) }
    val registeredPlates = remember { listOf("ABC-1234", "XYZ-9876", "DEF-5678") }

    LaunchedEffect(uiState.successMessage) {
        uiState.successMessage?.let {
            viewModel.clearMessages()
        }
    }

    HomeCarPlateInput(
        modifier = modifier,
        config = CarPlateInputConfig(
            primaryButton = ButtonConfig(
                text = "Adicionar placa",
                onClick = { plate ->
                    viewModel.registerEntry(plate)
                }
            ),
            validationMode = ValidationMode.REGISTERED_PLATES,
            registeredPlates = activeVehicles,
            warningMessage = "Essa placa já está registrada"
        ),
        plateTexts = uiState.plateText,
        onPlateTextChange = { newText ->
            viewModel.updatePlateText(newText)
        },
        isLoading = uiState.isLoading,
        onLoadingComplete = {
            isLoading.value = false
        },
    )
    uiState.errorMessage?.let { error ->
        LaunchedEffect(error) {
            viewModel.clearMessages()
        }
    }
}