package br.com.mendo.parkin_app.data.remote.api

import br.com.mendo.parkin_app.data.remote.dto.VehicleEntryRequest
import br.com.mendo.parkin_app.data.remote.dto.VehicleHistoryResponse
import br.com.mendo.parkin_app.data.remote.dto.VehicleResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ParkingApiService {
    @POST("parking")
    suspend fun registerEntry(@Body request: VehicleEntryRequest): Response<VehicleResponse>

    @POST("parking/{plate}/pay")
    suspend fun registerPayment(@Path("plate") plate: String): Response<VehicleResponse>

    @POST("parking/{plate}/out")
    suspend fun registerExit(@Path("plate") plate: String): Response<VehicleResponse>

    @GET("parking/{plate}")
    suspend fun getVehicleHistory(@Path("plate") plate: String): Response<VehicleHistoryResponse>
}