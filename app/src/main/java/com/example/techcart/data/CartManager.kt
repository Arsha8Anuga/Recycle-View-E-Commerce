package com.example.techcart.data

import com.example.techcart.model.CartItem
import com.example.techcart.model.Product

object CartManager {
    private val cartList = mutableListOf<CartItem>()

    fun addToCart(product: Product) {
        val existingItem = cartList.find { it.product.id == product.id }

        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartList.add(CartItem(product))
        }
    }

    fun removeFromCart(item: CartItem) {
        cartList.remove(item)
    }

    fun checkoutSelectedItems() {
        val selectedItems = cartList.filter { it.isSelected }

        selectedItems.forEach { item ->
            ProductRepository.updateSoldCount(item.product.id, item.quantity)
        }

        cartList.removeAll(selectedItems)
    }

    fun getCartItems(): List<CartItem> = cartList

    fun calculateTotalPrice(): Double {
        return cartList.filter { it.isSelected }
            .sumOf { it.product.price * it.quantity }
    }
}