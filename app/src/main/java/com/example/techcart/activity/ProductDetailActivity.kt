package com.example.techcart.activity

import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.techcart.R
import com.example.techcart.data.CartManager
import com.example.techcart.model.Product

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var img: ImageView
    private lateinit var name: TextView
    private lateinit var price: TextView
    private lateinit var rating: RatingBar
    private lateinit var sold: TextView
    private lateinit var desc: TextView
    private lateinit var btnAdd: Button
    private lateinit var btnBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        initView()
        setupBackButton()

        val product = getProductFromIntent()
        if (product != null) {
            bindData(product)
            setupAddToCart(product)
        } else {
            Toast.makeText(this, "Data produk tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun initView() {
        img = findViewById(R.id.imgDetail)
        name = findViewById(R.id.tvNameDetail)
        price = findViewById(R.id.tvPriceDetail)
        rating = findViewById(R.id.ratingDetail)
        sold = findViewById(R.id.tvSoldDetail)
        desc = findViewById(R.id.tvDescDetail)
        btnAdd = findViewById(R.id.btnAddCartDetail)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun setupBackButton() {
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun getProductFromIntent(): Product? {
        return intent.getSerializableExtra("product") as? Product
    }

    private fun bindData(product: Product) {
        val imagePath = product.imagePath
        if (imagePath.startsWith("content://") || imagePath.startsWith("file://")) {
            img.setImageURI(Uri.parse(imagePath))
        } else {
            val resId = imagePath.toIntOrNull() ?: R.mipmap.ic_launcher
            img.setImageResource(resId)
        }

        name.text = product.name
        price.text = "Rp %,d".format(product.price.toInt()).replace(',', '.')
        rating.rating = product.rating.coerceIn(0f, 5f)
        sold.text = "Terjual ${product.soldCount}"
        desc.text = product.description
    }

    private fun setupAddToCart(product: Product) {
        btnAdd.setOnClickListener {
            CartManager.addToCart(product) // Simpan ke manager
            Toast.makeText(
                this,
                "${product.name} ditambahkan ke keranjang",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}