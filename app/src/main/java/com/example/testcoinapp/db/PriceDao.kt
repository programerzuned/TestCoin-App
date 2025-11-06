package com.example.testcoin.data.db
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PriceDao {
    @Insert
    suspend fun insert(price: PriceEntity)

    @Query("SELECT * FROM prices ORDER BY id DESC LIMIT 1")
    suspend fun getLastPrice(): PriceEntity?
}
