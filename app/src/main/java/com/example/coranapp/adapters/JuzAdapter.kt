package com.example.coranapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.coranapp.R
import com.example.coranapp.models.Juz

class JuzAdapter(
    private val juzList: List<Juz>,
    private val onItemClick: (Juz) -> Unit
) : RecyclerView.Adapter<JuzAdapter.JuzViewHolder>() {

    class JuzViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val numberTextView: TextView = itemView.findViewById(R.id.juzNumber)
        val pagesTextView: TextView = itemView.findViewById(R.id.juzPages)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuzViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_juz, parent, false)
        return JuzViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: JuzViewHolder, position: Int) {
        val currentItem = juzList[position]
        holder.numberTextView.text = currentItem.displayName
        holder.pagesTextView.text = "Pages ${currentItem.pageRange}"

        // Gestion du clic sur l'élément
        holder.itemView.setOnClickListener {
            onItemClick(currentItem)
        }
    }

    override fun getItemCount() = juzList.size
}