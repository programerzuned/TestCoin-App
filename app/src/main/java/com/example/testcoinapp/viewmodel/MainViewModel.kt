package com.example.testcoin.data.viewmodel

import android.app.Activity
import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.livecoinrate.repository.PriceRepository
import com.stark.pay.utils.UtilMethods
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel(
    private val repo: PriceRepository,
    private val context: Context
) : ViewModel() {

    private val _price = MutableLiveData<Double>()
    val price: LiveData<Double> = _price

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun startPolling() {
        viewModelScope.launch(Dispatchers.IO) {
            while (true) {
                try {
                    // 🔹 Check internet first
                    if (!UtilMethods.isConnectionAvailable(context as Activity)) {
                        _error.postValue("No internet connection")
                    } else {
                        val newPrice = repo.fetchAndSavePrice()
                        if (newPrice != null) {
                            _price.postValue(newPrice)
                        } else {
                            _error.postValue("Failed to fetch price")
                        }
                    }
                } catch (e: Exception) {
                    _error.postValue(e.message ?: "Unknown error")
                }
                delay(6500)
            }
        }
    }
}
