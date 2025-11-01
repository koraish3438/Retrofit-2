package com.example.retrofit2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofit2.databinding.ActivityMainBinding
import com.example.retrofit2.databinding.ActivityProductBinding
import com.example.retrofit2.databinding.ProductItemListBinding


class ProductAdapter(private var product: List<ProductModelItem>): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {
    inner class ProductViewHolder(val binding: ProductItemListBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ProductItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val currentProduct = product[position]
        holder.binding.productName.text = currentProduct.title
        holder.binding.productPrice.text = "$${currentProduct.price}"
        holder.binding.productRating.text = currentProduct.rating.rate.toString()
        holder.binding.productDesc.text = currentProduct.description
        Glide.with(holder.itemView.context).load(currentProduct.image).into(holder.binding.productImage)
    }

    override fun getItemCount(): Int {
        return product.size
    }

    fun updateProducts(newProducts: List<ProductModelItem>) {
        product = newProducts
        notifyDataSetChanged()
    }
}