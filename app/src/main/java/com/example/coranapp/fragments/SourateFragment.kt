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

class SourateFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SourateAdapter
    private var sourateList: List<Sourate> = listOf()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_sourate, container, false)

        recyclerView = view.findViewById(R.id.sourateRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        recyclerView.setHasFixedSize(true)

        // Récupérer les données
        sourateList = QuranDataSource.getSourates()

        // Configurer l'adaptateur
        adapter = SourateAdapter(
            sourateList,
            onItemClick = { sourate ->
                // Ouvrir la sourate
                openSourate(sourate)
            },
            onFavoriteClick = { sourate ->
                // Basculer le statut de favori
                sourate.isFavorite = !sourate.isFavorite
                // Sauvegarder le changement
                saveFavoriteState(sourate)
            }
        )

        recyclerView.adapter = adapter

        return view
    }

    private fun openSourate(sourate: Sourate) {
        val intent = Intent(activity, SourateDetailActivity::class.java).apply {
            putExtra("SOURATE_EXTRA", sourate)
        }
        startActivity(intent)
    }

    private fun saveFavoriteState(sourate: Sourate) {
        // Implémenter la sauvegarde de l'état favori (SharedPreferences ou base de données)
    }
}