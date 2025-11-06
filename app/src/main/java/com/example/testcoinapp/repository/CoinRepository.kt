package com.example.livecoinrate.repository

import com.example.testcoin.data.db.PriceDao
import com.example.testcoin.data.db.PriceEntity
import com.exchange.app.network.RetrofitInstance
import java.math.BigDecimal
import java.math.RoundingMode

class PriceRepository(private val dao: PriceDao) {

    suspend fun fetchAndSavePrice(): Double? {
        return try {
            val response = RetrofitInstance.api.getPrice(
                "0x55d398326f99059fF775485246999027B3197955",
                "1000000000000000000",
                "0x7DDf164CEcfddd0f992299D033B5a11279A15929"
            )

            if (response.isSuccessful && response.body() != null) {
                val amount = response.body()?.result?.amount ?: return null
                val bigAmount = BigDecimal(amount)
                val price = bigAmount.divide(BigDecimal("1000000000000000000"), 8, RoundingMode.HALF_UP).toDouble()

                dao.insert(PriceEntity(price = price))
                price
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getLastPrice(): PriceEntity? {
        return dao.getLastPrice()
    }
}
