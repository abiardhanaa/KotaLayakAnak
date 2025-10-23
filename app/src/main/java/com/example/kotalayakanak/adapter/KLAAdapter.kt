package com.example.kotalayakanak.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kotalayakanak.R
import com.example.kotalayakanak.model.KLAItem

class KLAAdapter(
    private val klaList: List<KLAItem>,
    private val onItemClick: (KLAItem) -> Unit
) : RecyclerView.Adapter<KLAAdapter.KLAViewHolder>() {

    inner class KLAViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val kelurahanTextView: TextView = itemView.findViewById(R.id.tvKelurahan)
        val skorTextView: TextView = itemView.findViewById(R.id.tvSkor)

        fun bind(klaItem: KLAItem) {
            kelurahanTextView.text = klaItem.kelurahan
            skorTextView.text = "Total Skor: ${klaItem.total_nilai}"

            // Klik item
            itemView.setOnClickListener {
                onItemClick(klaItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KLAViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kla, parent, false)
        return KLAViewHolder(view)
    }

    override fun onBindViewHolder(holder: KLAViewHolder, position: Int) {
        holder.bind(klaList[position])
    }

    override fun getItemCount(): Int = klaList.size
}
