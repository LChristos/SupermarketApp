package com.example.supermarketapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.R
import com.example.supermarketapp.db.PurchaseHistory
import java.text.SimpleDateFormat
import java.util.Locale

class HistoryAdapter(
    private val onReorderClicked: (PurchaseHistory) -> Unit
) : ListAdapter<PurchaseHistory, HistoryAdapter.HistoryViewHolder>(HistoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_history, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(getItem(position), onReorderClicked)
    }

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dateTextView: TextView = itemView.findViewById(R.id.historyDateTextView)
        private val totalTextView: TextView = itemView.findViewById(R.id.historyTotalTextView)
        private val reorderButton: Button = itemView.findViewById(R.id.reorderButton)

        fun bind(purchase: PurchaseHistory, onReorderClicked: (PurchaseHistory) -> Unit) {
            //ημερομηνία
            val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            dateTextView.text = "Αγορά στις: ${dateFormat.format(purchase.purchaseDate)}"

            //τιμή
            totalTextView.text = "Σύνολο: ${String.format(Locale.GERMANY, "%.2f€", purchase.totalPrice)}"

            reorderButton.setOnClickListener {
                onReorderClicked(purchase)
            }
        }
    }
}

class HistoryDiffCallback : DiffUtil.ItemCallback<PurchaseHistory>() {
    override fun areItemsTheSame(oldItem: PurchaseHistory, newItem: PurchaseHistory): Boolean {
        return oldItem.id == newItem.id
    }
    override fun areContentsTheSame(oldItem: PurchaseHistory, newItem: PurchaseHistory): Boolean {
        return oldItem == newItem
    }
}