package com.example.techcart.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.techcart.R
import com.example.techcart.activity.ProductDetailActivity
import com.example.techcart.data.CartManager
import com.example.techcart.model.Product
import com.example.techcart.utils.AnimationUtils

class ProductAdapter(
    private var productList: List<Product>,
    private val onLongClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProduct: ImageView = itemView.findViewById(R.id.imgProduct)
        val tvProductName: TextView = itemView.findViewById(R.id.productName)
        val tvProductPrice: TextView = itemView.findViewById(R.id.productPrice)
        val ratingBar: RatingBar = itemView.findViewById(R.id.ratingBar)
        val tvSoldCount: TextView = itemView.findViewById(R.id.soldCount)
        val btnAddToCart: Button = itemView.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        if (product.imagePath.startsWith("content://") || product.imagePath.startsWith("file://")) {
            holder.imgProduct.setImageURI(Uri.parse(product.imagePath))
        } else {
            val resId = product.imagePath.toIntOrNull() ?: R.mipmap.ic_launcher
            holder.imgProduct.setImageResource(resId)
        }
        holder.tvProductName.text = product.name
        holder.tvProductPrice.text = "Rp %,d".format(product.price.toInt()).replace(',', '.')
        holder.ratingBar.rating = product.rating
        holder.tvSoldCount.text = "Terjual ${product.soldCount}"

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ProductDetailActivity::class.java)
            intent.putExtra("product", product)
            holder.itemView.context.startActivity(intent)
        }

        holder.btnAddToCart.setOnClickListener {
            CartManager.addToCart(product)
            Toast.makeText(holder.itemView.context, "${product.name} ditambah ke keranjang", Toast.LENGTH_SHORT).show()
        }

        holder.itemView.setOnLongClickListener {
            onLongClick(product)
            true
        }

        AnimationUtils.setFadeAnimation(holder.itemView)
    }

    override fun getItemCount(): Int = productList.size

    fun updateProducts(newList: List<Product>) {
        val diffCallback = object : DiffUtil.Callback() {
            override fun getOldListSize(): Int = productList.size
            override fun getNewListSize(): Int = newList.size

            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
                return productList[oldItemPosition].id == newList[newItemPosition].id
            }

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
                return productList[oldItemPosition] == newList[newItemPosition]
            }
        }

        val diffResult = DiffUtil.calculateDiff(diffCallback)
        val updatedList = newList.toMutableList()
        this.productList = updatedList
        diffResult.dispatchUpdatesTo(this)
    }
}