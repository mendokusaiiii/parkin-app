package br.com.mendo.parkin_app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles")
data class VehicleEntity(
    @PrimaryKey
    val plate : String,
    val entryTime : String,
    val exitTime : String? = null,
    val payment : String? = null,
    val status : String = "PARKED"
)