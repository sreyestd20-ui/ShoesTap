package com.tunombre.shoestap.model

import com.tunombre.shoestap.R

object DataProvider {

    fun returnShoeList(): List<Item> {
        return listOf(
            Item("Adidas Run", R.drawable.adidas_run, 59990.0),
            Item("Nike Air", R.drawable.nike_air, 79990.0),
            Item("Puma Street", R.drawable.puma_street, 49990.0),
            Item("Reebok Classic", R.drawable.reebok_classic, 45990.0)
        )
    }
}