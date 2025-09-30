package br.com.mendo.parkin_app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class VehicleEntryRequest(
    @SerializedName("plate")
    val plate : String
)

data class VehicleResponse(
    val plate : String,
    val time: String,
    val paid: Boolean,
    val left: Boolean
)

data class VehicleHistoryResponse(
    val plate: String,
    val times: List<TimeEntry>
)

data class TimeEntry(
    val `in`: String?,
    val out: String?,
    val paid: String?
)
