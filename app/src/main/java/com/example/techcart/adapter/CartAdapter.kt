package com.example.techcart.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.example.techcart.R
import androidx.recyclerview.widget.RecyclerView
import com.example.techcart.data.CartManager
import com.example.techcart.model.CartItem

class CartAdapter(
    private var cartItems: List<CartItem>,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cbSelect: CheckBox = itemView.findViewById(R.id.cbSelect)
        val imgCart: ImageView = itemView.findViewById(R.id.imgCart)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvQty: TextView = itemView.findViewById(R.id.tvQty)
        val btnMinus: Button = itemView.findViewById(R.id.btnMinus)
        val btnPlus: Button = itemView.findViewById(R.id.btnPlus)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]

        val imagePath = item.product.imagePath
        if (imagePath.startsWith("content://") || imagePath.startsWith("file://")) {
            holder.imgCart.setImageURI(Uri.parse(imagePath))
        } else {
            val resId = imagePath.toIntOrNull() ?: R.mipmap.ic_launcher
            holder.imgCart.setImageResource(resId)
        }

        holder.tvName.text = item.product.name
        holder.tvPrice.text = "Rp %,d".format(item.product.price.toInt()).replace(',', '.')
        holder.tvQty.text = item.quantity.toString()

        holder.cbSelect.setOnCheckedChangeListener(null)
        holder.cbSelect.isChecked = item.isSelected
        holder.cbSelect.setOnCheckedChangeListener { _, isChecked ->
            item.isSelected = isChecked
            onCartChanged()
        }

        holder.btnPlus.setOnClickListener {
            item.quantity++
            holder.tvQty.text = item.quantity.toString()
            onCartChanged()
        }

        holder.btnMinus.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                holder.tvQty.text = item.quantity.toString()
                onCartChanged()
            }
        }

        holder.btnDelete.setOnClickListener {
            CartManager.removeFromCart(item)

            notifyItemRemoved(position)
            notifyItemRangeChanged(position, cartItems.size)
            onCartChanged()
        }
    }

    override fun getItemCount(): Int = cartItems.size

}