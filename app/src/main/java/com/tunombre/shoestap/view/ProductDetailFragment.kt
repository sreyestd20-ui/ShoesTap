package com.tunombre.shoestap.view

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.tunombre.shoestap.R
import com.tunombre.shoestap.databinding.FragmentProductDetailBinding
import com.tunombre.shoestap.model.Cart
import com.tunombre.shoestap.model.Item

class ProductDetailFragment : Fragment() {

    private lateinit var binding: FragmentProductDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        binding = FragmentProductDetailBinding.inflate(inflater, container, false)

        val nombre = arguments?.getString("nombre")
        val precio = arguments?.getDouble("precio")
        val imagen = arguments?.getInt("imagen")

        binding.txtNombre.text = nombre
        binding.txtPrecio.text = "$$precio"

        if (imagen != null) {
            binding.imgProduct.setImageResource(imagen)
        }

        // 🔥 BOTÓN AGREGAR
        binding.btnAgregar.setOnClickListener {

            if (nombre != null && precio != null && imagen != null) {

                val item = Item(nombre, imagen, precio)
                Cart.addItem(item)

                Toast.makeText(requireContext(), "Agregado al carrito", Toast.LENGTH_SHORT).show()
            }
        }

        // 🔥 BOTÓN IR AL CARRITO
        binding.btnIrCarrito.setOnClickListener {

            val fragment = CartFragment()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }

        return binding.root
    }
}