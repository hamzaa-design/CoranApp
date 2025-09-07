package com.example.coranapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.coranapp.R
import com.example.coranapp.adapters.JuzAdapter
import com.example.coranapp.data.QuranDataSource
import com.example.coranapp.models.Juz

class JuzFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: JuzAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_juz, container, false)

        recyclerView = view.findViewById(R.id.juzRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(activity)
        recyclerView.setHasFixedSize(true)

        // Récupérer les données
        val juzList = QuranDataSource.getJuzList()

        // Configurer l'adaptateur
        adapter = JuzAdapter(juzList) { juz ->
            // Ouvrir le juz (à implémenter)
            openJuz(juz)
        }

        recyclerView.adapter = adapter

        return view
    }

    private fun openJuz(juz: Juz) {
        // Implémenter l'ouverture du juz
        // Pour l'instant, afficher un message
        // TODO: Implémenter l'écran de lecture
    }
}