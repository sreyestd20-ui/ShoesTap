package com.tunombre.shoestap.model

object Cart {

    val items = mutableListOf<Item>()

    fun addItem(item: Item) {
        items.add(item)
    }

    fun removeItem(item: Item) {
        items.remove(item)
    }

    fun clear() {
        items.clear()
    }
}