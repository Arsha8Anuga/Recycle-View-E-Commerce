package com.example.techcart.data

import com.example.techcart.model.Product

object ProductRepository {

    fun getAllProducts(): List<Product> {
        return ProductDummyData.getProducts()
    }

    fun getProductById(id: Int): Product? {
        return ProductDummyData.getProducts().find { it.id == id }
    }

    fun addProduct(product: Product) {
        ProductDummyData.addProduct(product)
    }

    fun updateSoldCount(productId: Int, quantity: Int) {
        val product = getProductById(productId)
        product?.let {
            it.soldCount += quantity
        }
    }

    fun deleteProduct(productId: Int) {
        val list = ProductDummyData.getProducts() as MutableList
        val iterator = list.iterator()
        while (iterator.hasNext()) {
            if (iterator.next().id == productId) {
                iterator.remove()
                break
            }
        }
    }
}