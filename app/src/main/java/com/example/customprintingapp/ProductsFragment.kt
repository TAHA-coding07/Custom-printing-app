package com.example.customprintingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductsFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_products, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. This is your expanded list of all products
        val productList = listOf(
            ProductCategory("T-Shirts", R.drawable.ic_tshirt),
            ProductCategory("Mugs", R.drawable.ic_mug),
            ProductCategory("Business Cards", R.drawable.ic_business_card),
            ProductCategory("Posters", R.drawable.ic_poster),
            ProductCategory("Custom Gifts", R.drawable.ic_mug),
            ProductCategory("Your Orders", R.drawable.ic_orders),
            ProductCategory("All Products", R.drawable.ic_product),
            ProductCategory("Contact Us", R.drawable.ic_contact),
            ProductCategory("Shopping Cart", R.drawable.shopping_cart),
            ProductCategory("Camera Upload", R.drawable.ic_menu_camera),
            ProductCategory("Gallery Upload", R.drawable.ic_menu_gallery)
        )

        // 2. Find the RecyclerView
        val recyclerView: RecyclerView = view.findViewById(R.id.products_recycler_view)

        // 3. Set its layout manager to a vertical list
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // 4. Create and set the adapter
        recyclerView.adapter = ProductAdapter(productList)
    }
}