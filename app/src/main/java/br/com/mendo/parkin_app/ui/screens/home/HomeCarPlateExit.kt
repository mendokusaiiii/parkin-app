package br.com.mendo.parkin_app.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.mendo.parkin_app.ui.viewmodels.HomeViewModel

@Preview
@Composable
fun HomeCarPlateExitPreview() {
    HomeCarPlateExit()
}

@Composable
fun HomeCarPlateExit(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val isLoading = remember { mutableStateOf(false) }
    val registeredPlates = remember { listOf("ABC-1234", "XYZ-9876", "DEF-5678") }

    HomeCarPlateInput(
        modifier = modifier,
        config = CarPlateInputConfig(
            primaryButton = ButtonConfig(
                text = "Pagamento",
                onClick = { plate ->
                    isLoading.value = true
                }
            ),
            secondaryButton = ButtonConfig(
                text = "Saída",
                onClick = { plate ->
                },
                enabledCondition = { plate, isComplete -> plate.isEmpty() }
            ),
            validationMode = ValidationMode.REGISTERED_PLATES,
            registeredPlates = registeredPlates
        ),
        isLoading = isLoading.value,
        onLoadingComplete = {
            isLoading.value = false
        }
    )
}