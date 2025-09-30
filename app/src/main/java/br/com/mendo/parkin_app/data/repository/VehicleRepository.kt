package br.com.mendo.parkin_app.data.repository

import br.com.mendo.parkin_app.data.local.entity.VehicleEntity
import br.com.mendo.parkin_app.data.remote.dto.VehicleHistoryResponse
import br.com.mendo.parkin_app.data.remote.dto.VehicleResponse

interface VehicleRepository {
    suspend fun registerEntry(plate: String): Result<VehicleResponse>
    suspend fun registerPayment(plate: String): Result<VehicleResponse>
    suspend fun registerExit(plate: String): Result<VehicleResponse>
    suspend fun getVehicleHistory(plate: String): Result<VehicleHistoryResponse>
    suspend fun getActiveVehiclePlates(): List<String>
    suspend fun getVehicleByPlate(plate: String): VehicleEntity?
}