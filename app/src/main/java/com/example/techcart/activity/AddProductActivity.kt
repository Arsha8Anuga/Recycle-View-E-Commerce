package com.example.techcart.activity

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.techcart.R
import com.example.techcart.data.ProductRepository
import com.example.techcart.model.Product

class AddProductActivity : AppCompatActivity() {
    private var selectedImageUri: Uri? = null
    private lateinit var imgPreview: ImageView

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            try {
                val contentResolver = applicationContext.contentResolver
                val takeFlags: Int = Intent.FLAG_GRANT_READ_URI_PERMISSION
                contentResolver.takePersistableUriPermission(it, takeFlags)
            } catch (e: Exception) {
                e.printStackTrace()
            }

            selectedImageUri = it
            imgPreview.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        val etName = findViewById<EditText>(R.id.etProductName)
        val etPrice = findViewById<EditText>(R.id.etProductPrice)
        val etDesc = findViewById<EditText>(R.id.etProductDesc)
        val btnSave = findViewById<Button>(R.id.btnSaveProduct)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        imgPreview = findViewById(R.id.imgProductPreview)

        btnBack.setOnClickListener { finish() }

        imgPreview.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val priceStr = etPrice.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (name.isNotEmpty() && priceStr.isNotEmpty() && selectedImageUri != null) {

                val newProduct = Product(
                    id = (System.currentTimeMillis() % 10000).toInt(),
                    name = name,
                    price = priceStr.toDouble(),
                    rating = 0.0f,
                    imagePath = selectedImageUri.toString(),
                    description = desc,
                    soldCount = 0
                )

                ProductRepository.addProduct(newProduct)

                Toast.makeText(this, "Produk $name berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Lengkapi data dan pilih gambar!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}