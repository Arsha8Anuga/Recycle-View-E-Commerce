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

    private var selectedImageResId: Int = R.drawable.ic_launcher_background
    private lateinit var imgPreview: ImageView

    private val getContent = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val imageUri: Uri? = result.data?.data
            if (imageUri != null) {
                imgPreview.setImageURI(imageUri)
                Toast.makeText(this, "Gambar berhasil dimuat ke pratinjau", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        val etName = findViewById<EditText>(R.id.etProductName)
        val etPrice = findViewById<EditText>(R.id.etProductPrice)
        val etDesc = findViewById<EditText>(R.id.etProductDesc)
        val btnSave = findViewById<Button>(R.id.btnSaveProduct)
        imgPreview = findViewById(R.id.imgProductPreview)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        imgPreview.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            getContent.launch(intent)
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val price = etPrice.text.toString()
            val desc = etDesc.text.toString()

            if (name.isNotEmpty() && price.isNotEmpty()) {
                val newProduct = Product(
                    id = (System.currentTimeMillis() % 10000).toInt(),
                    name = name,
                    price = price.toDouble(),
                    rating = 5.0f,
                    imageResId = selectedImageResId,
                    description = desc,
                    soldCount = 0
                )

                ProductRepository.addProduct(newProduct)
                Toast.makeText(this, "Produk $name berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Nama dan Harga tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}