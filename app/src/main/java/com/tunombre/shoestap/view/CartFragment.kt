package com.tunombre.shoestap.view

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.tunombre.shoestap.databinding.FragmentCartBinding
import com.tunombre.shoestap.model.Cart
import com.tunombre.shoestap.adapter.CartAdapter

class CartFragment : Fragment() {

    private lateinit var binding: FragmentCartBinding
    private lateinit var adapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        binding = FragmentCartBinding.inflate(inflater, container, false)

        adapter = CartAdapter(Cart.items) { item ->
            Cart.removeItem(item)
            actualizarTotal()
            adapter.notifyDataSetChanged()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        binding.btnVaciar.setOnClickListener {
            Cart.clear()
            actualizarTotal()
            adapter.notifyDataSetChanged()
        }

        actualizarTotal()

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        actualizarTotal()
        adapter.notifyDataSetChanged()
    }

    private fun actualizarTotal() {
        val total = Cart.items.sumOf { it.precio }

        if (Cart.items.isEmpty()) {
            binding.txtTotal.text = "Carrito vacío"
        } else {
            binding.txtTotal.text = "Total: $$total"
        }
    }
}