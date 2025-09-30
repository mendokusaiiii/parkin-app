package br.com.mendo.parkin_app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.mendo.parkin_app.data.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _activeVehicles = MutableStateFlow<List<String>>(emptyList())
    val activeVehicles: StateFlow<List<String>> = _activeVehicles.asStateFlow()

    init {
        loadActiveVehicles()
    }

    fun registerEntry(plate: String) {
        viewModelScope.launch {
            println("DEBUG: HomeViewModel - Registrando placa: '$plate'")
            _uiState.update { it.copy(isLoading = true) }

            val result = vehicleRepository.registerEntry(plate)
            result.fold(
                onSuccess = {
                    println("DEBUG: HomeViewModel - Sucesso!")
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Veículo registrado com sucesso!",
                            plateText = "" // Limpa o campo
                        )
                    }
                    loadActiveVehicles()
                },
                onFailure = { error ->
                    println("DEBUG: HomeViewModel - Erro: ${error.message}")
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Erro desconhecido"
                        )
                    }
                }
            )
        }
    }

    fun registerPayment(plate: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val result = vehicleRepository.registerPayment(plate)
            result.fold(
                onSuccess = {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Pagamento registrado com sucesso!"
                        )
                    }
                    loadActiveVehicles()
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Erro no pagamento"
                        )
                    }
                }
            )
        }
    }

    fun registerExit(plate: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val vehicle = vehicleRepository.getVehicleByPlate(plate)
            if (vehicle?.status != "PAID") {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Pagamento não realizado"
                    )
                }
                return@launch
            }

            val result = vehicleRepository.registerExit(plate)
            result.fold(
                onSuccess = {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Saída registrada com sucesso!"
                        )
                    }
                    loadActiveVehicles()
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Erro na saída"
                        )
                    }
                }
            )
        }
    }

    private fun loadActiveVehicles() {
        viewModelScope.launch {
            val vehicles = vehicleRepository.getActiveVehiclePlates()
            _activeVehicles.value = vehicles
        }
    }

    fun clearMessages() {
        _uiState.update {
            it.copy(errorMessage = null, successMessage = null)
        }
    }

    fun updatePlateText(text: String) {
        _uiState.update { it.copy(plateText = text) }
    }
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val plateText: String = "",
    val errorMessage: String? = null,
    val successMessage: String? = null
)