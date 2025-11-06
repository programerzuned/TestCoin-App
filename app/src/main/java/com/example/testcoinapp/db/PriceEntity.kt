package com.example.testcoin.data.db
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prices")
data class PriceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val price: Double
)
