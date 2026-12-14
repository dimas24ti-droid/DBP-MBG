package com.example.dbp_mbg

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import com.example.dbp_mbg.databinding.ActivityBaseBinding

open class BaseActivity : AppCompatActivity() {
    protected lateinit var binding: ActivityBaseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityBaseBinding.inflate(layoutInflater)
            setContentView(binding.root)

            if (savedInstanceState == null) {
                replaceFragment(HomeFragment())
            }

            binding.bottomNavView.setOnItemSelectedListener {
                when (it.itemId) {
                    R.id.nav_home -> {
                        replaceFragment(HomeFragment())
                        true
                    }
                    R.id.nav_stok -> {
                        replaceFragment(Fragment1())
                        true
                    }
                    R.id.nav_produksi -> {
                        replaceFragment(Fragment2())
                        true
                    }
                    R.id.nav_distribusi -> {
                        replaceFragment(Fragment3())
                        true
                    }
                    R.id.nav_more -> {
                        replaceFragment(MoreFragment())
                        true
                    }
                    else -> false
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    protected fun setupToolbar(toolbar: Toolbar, title: String, showBack: Boolean = true) {
        try {
            setSupportActionBar(toolbar)
            supportActionBar?.title = title
            supportActionBar?.setDisplayHomeAsUpEnabled(showBack)
            if (showBack) {
                toolbar.setNavigationOnClickListener {
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    protected fun replaceFragment(fragment: Fragment) {
        try {
            supportFragmentManager.beginTransaction()
                .replace(binding.fragmentContainer.id, fragment)
                .commit()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
