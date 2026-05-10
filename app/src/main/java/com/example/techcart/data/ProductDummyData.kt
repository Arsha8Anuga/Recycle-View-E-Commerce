package com.example.techcart.data

import com.example.techcart.R
import com.example.techcart.model.Product

object ProductDummyData {

    private var productList: MutableList<Product>? = null

    fun getProducts(): List<Product> {
        if (productList == null) {
            productList = mutableListOf(
                Product(1, "Mechanical Keyboard RGB", 450000.0, 4.8f, R.drawable.ic_launcher_background, "Keyboard gaming mechanical switch blue dengan RGB.", 120),
                Product(2, "Gaming Mouse Pro", 275000.0, 4.6f, R.drawable.ic_launcher_background, "Mouse gaming presisi tinggi 7200 DPI.", 89),
                Product(3, "Headset Gaming 7.1", 390000.0, 4.7f, R.drawable.ic_launcher_background, "Headset surround sound dengan mic noise cancelling.", 65),
                Product(4, "SSD NVMe 512GB", 680000.0, 4.9f, R.drawable.ic_launcher_background, "SSD NVMe performa tinggi untuk gaming.", 142),
                Product(5, "Gaming Monitor 24 Inch", 1850000.0, 4.8f, R.drawable.ic_launcher_background, "Monitor 144Hz Full HD ultra smooth.", 47),
                Product(6, "Wireless Controller", 520000.0, 4.5f, R.drawable.ic_launcher_background, "Controller wireless kompatibel multi-platform.", 76),
                Product(7, "Gaming Chair X", 2150000.0, 4.6f, R.drawable.ic_launcher_background, "Kursi gaming ergonomis premium.", 31),
                Product(8, "Webcam HD 1080p", 325000.0, 4.4f, R.drawable.ic_launcher_background, "Webcam HD cocok streaming dan meeting.", 58),
                Product(9, "Gaming Mousepad XL", 95000.0, 4.5f, R.drawable.ic_launcher_background, "Mousepad anti-slip ukuran ekstra besar.", 101),
                Product(10, "Bluetooth Speaker Mini", 240000.0, 4.3f, R.drawable.ic_launcher_background, "Speaker portable dengan bass kuat.", 84)
            )
        }
        return productList!!
    }

    fun addProduct(product: Product) {
        getProducts()
        productList?.add(0, product)
    }
}