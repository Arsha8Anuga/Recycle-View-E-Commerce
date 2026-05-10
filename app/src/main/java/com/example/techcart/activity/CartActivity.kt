package com.example.techcart.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techcart.R
import com.example.techcart.adapter.CartAdapter
import com.example.techcart.data.CartManager

class CartActivity : AppCompatActivity() {

    private lateinit var btnBack: ImageButton
    private lateinit var rvCart: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnCheckout: Button
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        initView()
        setupRecyclerView()
        setupClickListeners()
        updateTotalDisplay()
    }

    private fun initView() {
        btnBack = findViewById(R.id.btnBackCart)
        rvCart = findViewById(R.id.rvCart)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        btnCheckout = findViewById(R.id.btnCheckout)
    }

    private fun setupRecyclerView() {
        val items = CartManager.getCartItems()

        cartAdapter = CartAdapter(items) {
            updateTotalDisplay()
        }

        rvCart.apply {
            layoutManager = LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
        }
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnCheckout.setOnClickListener {
            if (CartManager.calculateTotalPrice() > 0) {
                val intent = Intent(this, CheckoutActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Keranjang kosong atau belum ada yang dipilih", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateTotalDisplay() {
        val total = CartManager.calculateTotalPrice()
        val formattedPrice = "Rp %,d".format(total.toInt()).replace(',', '.')
        tvTotalPrice.text = formattedPrice
    }
}