package com.example.coranapp.com.example.coranapp

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.coranapp.R
import com.example.coranapp.fragments.FavoritesFragment // Ajoutez cette ligne
import com.example.coranapp.fragments.JuzFragment      // Ajoutez cette ligne
import com.example.coranapp.fragments.SourateFragment // Ajoutez cette ligne
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Configuration de la ViewPager et des tabs
        viewPager = findViewById(R.id.viewPager)
        tabLayout = findViewById(R.id.tabLayout)

        setupViewPager()
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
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
        viewPager.adapter = adapter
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