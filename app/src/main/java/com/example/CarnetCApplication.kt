package com.example

import android.app.Application
import com.example.data.local.CarnetCDatabase
import com.example.data.repository.CarnetCRepository

class CarnetCApplication : Application() {
    val database: CarnetCDatabase by lazy { CarnetCDatabase.getInstance(this) }
    val repository: CarnetCRepository by lazy { CarnetCRepository(database) }
}
