package com.example.miprimerroom.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface AnimalDao {

    @Insert
    suspend fun insertar(animal: Animal)

    @Update
    suspend fun actualizar(animal: Animal)

    @Delete
    suspend fun eliminar(animal: Animal)

    @Query("SELECT * FROM animal ORDER BY nombre ASC")
    fun obtenerTodos(): LiveData<List<Animal>>

    @Query("SELECT * FROM animal WHERE nombre = :nombre LIMIT 1")
    fun buscarPorNombre(nombre: String): LiveData<Animal>
}
