package com.tunombre.shoestap

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tunombre.shoestap.view.ProductListFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ProductListFragment())
                .commit()
        }
    }
}