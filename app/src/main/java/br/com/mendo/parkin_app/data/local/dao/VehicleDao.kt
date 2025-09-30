package br.com.mendo.parkin_app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import br.com.mendo.parkin_app.data.local.entity.VehicleEntity

@Dao
interface VehicleDao {
    @Query("SELECT * FROM vehicles")
    suspend fun getAllVehicles(): List<VehicleEntity>

    @Query("SELECT * FROM vehicles WHERE plate = :plate")
    suspend fun getVehicleByPlate(plate: String): VehicleEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: VehicleEntity)

    @Update
    suspend fun updateVehicle(vehicle: VehicleEntity)

    @Query("DELETE FROM vehicles WHERE plate = :plate")
    suspend fun deleteVehicle(plate: String)

    @Query("SELECT plate FROM vehicles WHERE status = 'PARKED' OR status = 'PAID'")
    suspend fun getActiveVehiclePlates(): List<String>
}