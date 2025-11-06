package com.example.livecoinrate.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.testcoin.data.db.PriceDao
import com.example.testcoin.data.db.PriceEntity

@Database(entities = [PriceEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun priceDao(): PriceDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "price_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
