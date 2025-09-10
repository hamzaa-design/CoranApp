package com.example.coranapp

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.coranapp.databinding.ActivityMainBinding
import com.example.coranapp.fragments.FavoritesFragment
import com.example.coranapp.fragments.JuzFragment
import com.example.coranapp.fragments.SourateFragment
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialiser le binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configuration de la ViewPager et des tabs
        setupViewPager()
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = "SOURATE"
                1 -> tab.text = "JUZ'"
                2 -> tab.text = "FAVORIS"
            }
        }.attach()

        // Gestion des clics sur les icônes
        findViewById<ImageView>(R.id.search_icon).setOnClickListener {
            // Ouvrir la recherche
            showSearchDialog()
        }

        findViewById<ImageView>(R.id.settings_icon).setOnClickListener {
            // Ouvrir les paramètres
            showSettings()
        }
    }

    private fun setupViewPager() {
        val adapter = ViewPagerAdapter(this)
        adapter.addFragment(SourateFragment(), "SOURATE")
        adapter.addFragment(JuzFragment(), "JUZ'")
        adapter.addFragment(FavoritesFragment(), "FAVORIS")
        binding.viewPager.adapter = adapter
    }

    private fun showSearchDialog() {
        // Implémentez la recherche ici
    }

    private fun showSettings() {
        // Implémentez les paramètres ici
    }
}

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    private val fragments = mutableListOf<Fragment>()
    private val titles = mutableListOf<String>()

    fun addFragment(fragment: Fragment, title: String) {
        fragments.add(fragment)
        titles.add(title)
    }

    override fun getItemCount(): Int = fragments.size

    override fun createFragment(position: Int): Fragment = fragments[position]
}