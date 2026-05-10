package com.example.techcart.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.techcart.R
import com.example.techcart.data.CartManager

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val tvSummary = findViewById<TextView>(R.id.tvOrderSummary)
        val tvTotal = findViewById<TextView>(R.id.tvTotalCheckout)
        val btnPay = findViewById<Button>(R.id.btnConfirmPayment)

        val selectedItems = CartManager.getCartItems().filter { it.isSelected }
        var summaryText = ""
        selectedItems.forEach {
            summaryText += "${it.product.name} x${it.quantity}\n"
        }
        tvSummary.text = summaryText

        val total = CartManager.calculateTotalPrice()
        tvTotal.text = "Total Bayar: Rp %,d".format(total.toInt()).replace(',', '.')

        btnPay.setOnClickListener {
            CartManager.checkoutSelectedItems()

            Toast.makeText(this, "Pembayaran Berhasil! Sold count bertambah.", Toast.LENGTH_LONG).show()

            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}