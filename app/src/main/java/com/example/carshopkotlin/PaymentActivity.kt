package com.example.carshopkotlin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.carshopkotlin.databinding.ActivityPaymentBinding
import java.text.DecimalFormat

class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private val formatter = DecimalFormat("#,###")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val carName = intent.getStringExtra("CAR_NAME") ?: ""
        val originalPrice = intent.getDoubleExtra("CAR_PRICE", 0.0)
        val discountedPrice = originalPrice - (originalPrice * 0.05)
        var totalPrice = discountedPrice

        binding.tvCarName.text = carName
        binding.tvOriginalPrice.text = "Original: $${formatter.format(originalPrice)}"
        binding.tvDiscountedPrice.text = "With 5% discount: $${formatter.format(discountedPrice)}"
        binding.tvTotalPrice.text = "$${formatter.format(totalPrice)}"
        binding.tvBottomTotal.text = "Total $${formatter.format(totalPrice)}"

        when {
            carName.contains("BMW") -> binding.ivCar.setImageResource(R.drawable.bmw)
            carName.contains("Mercedes") -> binding.ivCar.setImageResource(R.drawable.mercedes)
            carName.contains("Porsche") -> binding.ivCar.setImageResource(R.drawable.porsche)
            carName.contains("Ferrari") -> binding.ivCar.setImageResource(R.drawable.ferrari)
        }

        binding.rbStandard.isChecked = true
        binding.rbExpress.isChecked = false

        binding.layoutStandard.setOnClickListener {
            binding.rbStandard.isChecked = true
            binding.rbExpress.isChecked = false
            totalPrice = discountedPrice
            updateTotal(totalPrice)
        }

        binding.layoutExpress.setOnClickListener {
            binding.rbStandard.isChecked = false
            binding.rbExpress.isChecked = true
            totalPrice = discountedPrice + 1700
            updateTotal(totalPrice)
        }

        binding.rbStandard.setOnClickListener {
            binding.layoutStandard.performClick()
        }

        binding.rbExpress.setOnClickListener {
            binding.layoutExpress.performClick()
        }

        binding.btnPay.setOnClickListener {
            startActivity(Intent(this, SuccessActivity::class.java))
            finish()
        }
    }

    private fun updateTotal(totalPrice: Double) {
        binding.tvTotalPrice.text = "$${formatter.format(totalPrice)}"
        binding.tvBottomTotal.text = "Total $${formatter.format(totalPrice)}"
    }
}