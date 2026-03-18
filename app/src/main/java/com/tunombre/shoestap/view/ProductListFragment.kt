package com.tunombre.shoestap.view

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.tunombre.shoestap.databinding.FragmentProductListBinding
import com.tunombre.shoestap.model.DataProvider
import com.tunombre.shoestap.adapter.ProductAdapter
import com.tunombre.shoestap.R

class ProductListFragment : Fragment() {

    private lateinit var binding: FragmentProductListBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentProductListBinding.inflate(inflater, container, false)

        val adapter = ProductAdapter(DataProvider.returnShoeList()) { item ->

            val fragment = ProductDetailFragment()

            val bundle = Bundle()
            bundle.putString("nombre", item.nombre)
            bundle.putDouble("precio", item.precio)
            bundle.putInt("imagen", item.imagen) // 🔥 IMPORTANTE

            fragment.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        return binding.root
    }
}