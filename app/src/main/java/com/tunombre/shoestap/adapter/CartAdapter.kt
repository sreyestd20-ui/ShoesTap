package com.tunombre.shoestap.adapter

import android.view.*
import androidx.recyclerview.widget.RecyclerView
import com.tunombre.shoestap.databinding.ItemProductBinding
import com.tunombre.shoestap.model.Item

class CartAdapter(
    private val lista: MutableList<Item>,
    private val onDelete: (Item) -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]

        holder.binding.txtNombre.text = item.nombre
        holder.binding.txtPrecio.text = "$${item.precio}"

        holder.itemView.setOnLongClickListener {
            onDelete(item)
            true
        }
    }
}