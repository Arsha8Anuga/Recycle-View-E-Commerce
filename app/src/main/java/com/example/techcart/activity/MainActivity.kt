package com.example.techcart.activity

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techcart.R
import com.example.techcart.adapter.ProductAdapter
import com.example.techcart.data.ProductRepository
import com.example.techcart.model.Product
import com.example.techcart.utils.GridSpacingItemDecoration
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private lateinit var fabAddProduct: FloatingActionButton
    private lateinit var btnGoToCart: ImageButton
    private lateinit var productAdapter: ProductAdapter

    private var productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        loadProducts()
        setupRecyclerView()
        setupSearch()

        fabAddProduct.setOnClickListener {
            val intent = Intent(this, AddProductActivity::class.java)
            startActivity(intent)
        }

        btnGoToCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadProducts()
        productAdapter.updateProducts(productList)
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.searchView)
        fabAddProduct = findViewById(R.id.fabAddProduct)
        btnGoToCart = findViewById(R.id.btnGoToCart)
    }

    private fun loadProducts() {
        val latestData = ProductRepository.getAllProducts()
        productList.clear()
        productList.addAll(latestData)
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(productList) { product ->
            showDeleteDialog(product)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)

        val spacingInPixels = try {
            resources.getDimensionPixelSize(R.dimen.spacing_2dp)
        } catch (e: Exception) {
            32
        }

        recyclerView.addItemDecoration(GridSpacingItemDecoration(2, spacingInPixels, true))
        recyclerView.adapter = productAdapter
    }

    private fun setupSearch() {
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filterProducts(newText ?: "")
                return true
            }
        })
    }

    private fun showDeleteDialog(product: Product) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Hapus Produk")
            .setMessage("Apakah Anda yakin ingin menghapus ${product.name}?")
            .setPositiveButton("Hapus") { _, _ ->
                ProductRepository.deleteProduct(product.id)
                loadProducts()
                productAdapter.updateProducts(productList)
                Toast.makeText(this, "Produk dihapus", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun filterProducts(query: String) {
        val filteredList = if (query.isEmpty()) {
            ProductRepository.getAllProducts()
        } else {
            productList.filter {
                it.name.contains(query, ignoreCase = true)
            }
        }
        productAdapter.updateProducts(filteredList)
    }
}