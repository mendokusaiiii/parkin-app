package br.com.mendo.parkin_app.data.repository

import br.com.mendo.parkin_app.data.local.dao.VehicleDao
import br.com.mendo.parkin_app.data.local.entity.VehicleEntity
import br.com.mendo.parkin_app.data.remote.api.ParkingApiService
import br.com.mendo.parkin_app.data.remote.dto.VehicleEntryRequest
import br.com.mendo.parkin_app.data.remote.dto.VehicleHistoryResponse
import br.com.mendo.parkin_app.data.remote.dto.VehicleResponse
import javax.inject.Inject

class VehicleRepositoryImpl @Inject constructor(
    private val apiService: ParkingApiService,
    private val vehicleDao: VehicleDao
): VehicleRepository {
    override suspend fun registerEntry(plate: String): Result<VehicleResponse> {
        return try {
            println("DEBUG: Iniciando registro da placa: '$plate'")
            val request = VehicleEntryRequest(plate)
            println("DEBUG: Request objeto: $request")

            val response = apiService.registerEntry(request)
            println("DEBUG: Response code: ${response.code()}")
            println("DEBUG: Response message: ${response.message()}")

            if (response.isSuccessful) {
                response.body()?.let { vehicleResponse ->
                    println("DEBUG: Sucesso - Response body: $vehicleResponse")
                    vehicleDao.insertVehicle(
                        VehicleEntity(
                            plate = vehicleResponse.plate,
                            entryTime = vehicleResponse.time,
                            status = "PARKED"
                        )
                    )
                    Result.success(vehicleResponse)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                val errorBody = response.errorBody()?.string()
                println("DEBUG: Erro 400 - Error body: $errorBody")
                Result.failure(Exception("API Error: ${response.code()} - $errorBody"))
            }
        } catch (e: Exception) {
            println("DEBUG: Exception capturada: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun registerPayment(plate: String): Result<VehicleResponse> {
        return try {
            val response = apiService.registerPayment(plate)
            if (response.isSuccessful) {
                response.body()?.let { vehicleResponse ->
                    vehicleDao.getVehicleByPlate(plate)?.let { vehicle ->
                        vehicleDao.updateVehicle(
                            vehicle.copy(
                                payment = vehicleResponse.time,
                                status = "PAID"
                            )
                        )
                    }
                    Result.success(vehicleResponse)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun registerExit(plate: String): Result<VehicleResponse> {
        return try {
            val response = apiService.registerExit(plate)
            if (response.isSuccessful) {
                response.body()?.let { vehicleResponse ->
                    vehicleDao.getVehicleByPlate(plate)?.let { vehicle ->
                        vehicleDao.updateVehicle(
                            vehicle.copy(
                                exitTime = vehicleResponse.time,
                                status = "EXITED"
                            )
                        )
                    }
                    Result.success(vehicleResponse)
                } ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getVehicleHistory(plate: String): Result<VehicleHistoryResponse> {
        return try {
            val response = apiService.getVehicleHistory(plate)
            if (response.isSuccessful) {
                response.body()?.let { Result.success(it) }
                    ?: Result.failure(Exception("Empty response body"))
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getActiveVehiclePlates(): List<String> {
        return vehicleDao.getActiveVehiclePlates()
    }

    override suspend fun getVehicleByPlate(plate: String): VehicleEntity? {
        return vehicleDao.getVehicleByPlate(plate)
    }
}