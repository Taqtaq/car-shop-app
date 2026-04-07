package com.example.carshopkotlin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.carshopkotlin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cardBmw.setOnClickListener {
            openPaymentPage("BMW M3", 38000.0)
        }

        binding.cardMercedes.setOnClickListener {
            openPaymentPage("Mercedes-Benz CLA", 46400.0)
        }

        binding.cardPorsche.setOnClickListener {
            openPaymentPage("Porsche 911 GT3 RS", 189000.0)
        }

        binding.cardFerrari.setOnClickListener {
            openPaymentPage("Ferrari 488 Spider", 260000.0)
        }
    }

    private fun openPaymentPage(name: String, price: Double) {
        val intent = Intent(this, PaymentActivity::class.java)
        intent.putExtra("CAR_NAME", name)
        intent.putExtra("CAR_PRICE", price)
        startActivity(intent)
    }
}