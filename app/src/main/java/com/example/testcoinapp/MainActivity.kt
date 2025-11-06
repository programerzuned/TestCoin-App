package com.example.testcoinapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.livecoinrate.data.AppDatabase
import com.example.livecoinrate.repository.PriceRepository
import com.example.testcoin.data.viewmodel.MainViewModel
import com.example.testcoinapp.databinding.ActivityMainBinding
import com.stark.pay.utils.UtilMethods

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setContentView(binding.root)

        val dao = AppDatabase.Companion.getDatabase(this).priceDao()
        val repo = PriceRepository(dao)

        // ViewModel setup
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MainViewModel(repo,this@MainActivity) as T
            }
        }).get(MainViewModel::class.java)

        setupUI()
        observeData()

        // Start polling prices
        if (UtilMethods.isConnectionAvailable(this)) {
            viewModel.startPolling()
        } else {
            UtilMethods.showToastMessage(this, "No internet connection")
        }
    }

    private fun setupUI() {
        binding.btnBuy.setOnClickListener {
            if (UtilMethods.isConnectionAvailable(this)) {
                UtilMethods.showToastMessage(this, "Buy simulated!")
            } else {
                UtilMethods.showToastMessage(this, "Please connect to the internet")
            }
        }

        binding.btnSell.setOnClickListener {
            if (UtilMethods.isConnectionAvailable(this)) {
                UtilMethods.showToastMessage(this, "Sell simulated!")
            } else {
                UtilMethods.showToastMessage(this, "Please connect to the internet")
            }
        }
    }

    private fun observeData() {
        viewModel.price.observe(this) { price ->
            binding.progress.visibility = View.GONE
            binding.tvError.visibility = View.GONE
            binding.tvPrice.text = "Price: $price"
        }

        viewModel.error.observe(this) { err ->
            binding.progress.visibility = View.GONE
            binding.tvError.visibility = View.VISIBLE
            binding.tvError.text = err
        }
    }
}