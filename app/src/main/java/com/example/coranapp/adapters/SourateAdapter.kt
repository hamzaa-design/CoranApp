package com.example.coranapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.coranapp.R
import com.example.coranapp.models.Sourate

class SourateAdapter(
    private val sourateList: List<Sourate>,
    private val onItemClick: (Sourate) -> Unit,
    private val onFavoriteClick: (Sourate) -> Unit
) : RecyclerView.Adapter<SourateAdapter.SourateViewHolder>() {

    class SourateViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.sourateName)
        val detailsTextView: TextView = itemView.findViewById(R.id.sourateDetails)
        val favoriteIcon: ImageView = itemView.findViewById(R.id.favoriteIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SourateViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sourate, parent, false)
        return SourateViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: SourateViewHolder, position: Int) {
        val currentItem = sourateList[position]

        holder.nameTextView.text = currentItem.name
        holder.detailsTextView.text = "${currentItem.type} - ${currentItem.verseCount} Ayāt"

        // Mettre à jour l'icône de favori
        val favoriteIcon = if (currentItem.isFavorite) {
            R.drawable.ic_bookmark_filled
        } else {
            R.drawable.ic_bookmark
        }
        holder.favoriteIcon.setImageResource(favoriteIcon)

        // Gestion du clic sur l'élément
        holder.itemView.setOnClickListener {
            onItemClick(currentItem)
        }

        // Gestion du clic sur l'icône de favori
        holder.favoriteIcon.setOnClickListener {
            onFavoriteClick(currentItem)
            notifyItemChanged(position) // Rafraîchir l'élément
        }
    }

    override fun getItemCount() = sourateList.size
}