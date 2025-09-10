package com.example.coranapp.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.coranapp.R
import com.example.coranapp.SourateDetailActivity
import com.example.coranapp.adapters.SourateAdapter
import com.example.coranapp.data.QuranDataSource
import com.example.coranapp.models.Sourate

class FavoritesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SourateAdapter
    private var favoriteSourates: List<Sourate> = listOf()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)

        recyclerView = view.findViewById(R.id.favoritesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        recyclerView.setHasFixedSize(true)

        // Charger les favoris
        loadFavorites()

        // Configurer l'adaptateur
        adapter = SourateAdapter(
            favoriteSourates,
            onItemClick = { sourate ->
                // Ouvrir la sourate
                openSourate(sourate)
            },
            onFavoriteClick = { sourate ->
                // Retirer des favoris
                removeFromFavorites(sourate)
            }
        )

        recyclerView.adapter = adapter

        return view
    }

    private fun loadFavorites() {
        // Implémenter le chargement des favoris depuis le stockage
        favoriteSourates = QuranDataSource.getSourates().filter { it.isFavorite }
    }

    private fun openSourate(sourate: Sourate) {
        val intent = Intent(activity, SourateDetailActivity::class.java).apply {
            putExtra("SOURATE_EXTRA", sourate)
        }
        startActivity(intent)
    }

    private fun removeFromFavorites(sourate: Sourate) {
        // Implémenter la suppression des favoris
        sourate.isFavorite = false
        loadFavorites()
        adapter.notifyDataSetChanged()
    }

    override fun onResume() {
        super.onResume()
        // Recharger les favoris à chaque affichage du fragment
        loadFavorites()
        adapter.notifyDataSetChanged()
    }
}