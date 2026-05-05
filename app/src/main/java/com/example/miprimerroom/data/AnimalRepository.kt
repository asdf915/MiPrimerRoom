package com.example.miprimerroom.data

import android.app.Application
import androidx.lifecycle.LiveData

class AnimalRepository(application: Application) {
    private val animalDao: AnimalDao = AnimalDatabase.getInstance(application).animalDao()

    // En Kotlin con Room, usamos 'suspend' en lugar de un Executor manual
    suspend fun insertar(animal: Animal) {
        animalDao.insertar(animal)
    }

    fun obtenerAnimales(): LiveData<List<Animal>> {
        return animalDao.obtenerTodos()
    }
}