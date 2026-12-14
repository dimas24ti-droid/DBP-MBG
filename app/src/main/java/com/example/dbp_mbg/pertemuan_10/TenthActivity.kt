package com.example.dbp_mbg.pertemuan_10

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.dbp_mbg.R
import com.example.dbp_mbg.databinding.ActivityTenthBinding
import com.google.android.material.tabs.TabLayoutMediator

class TenthActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTenthBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTenthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val tabsAdapter = TenthTabsAdapter(this)
        binding.viewPager.adapter = tabsAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Porsi Dapur"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_stok)
                    val badge = tab.getOrCreateBadge()
                    badge.isVisible = true
                    badge.number = 1250
                }
                1 -> {
                    tab.text = "Rekap Gizi"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_produksi)
                    val badge = tab.getOrCreateBadge()
                    badge.isVisible = true
                }
                2 -> {
                    tab.text = "Menu MBG"
                    tab.icon = ContextCompat.getDrawable(this, R.drawable.ic_distribusi)
                }
            }
        }.attach()
    }
}
