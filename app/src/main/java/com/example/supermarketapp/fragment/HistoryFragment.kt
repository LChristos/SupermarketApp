package com.example.supermarketapp.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.R
import com.example.supermarketapp.SupermarketApplication
import com.example.supermarketapp.adapter.*
import com.example.supermarketapp.viewmodel.*
import kotlinx.coroutines.launch

class HistoryFragment : Fragment(R.layout.fragment_history) {

    private lateinit var historyAdapter: HistoryAdapter

    private val viewModel: HistoryViewModel by viewModels {
        HistoryViewModelFactory(
            (requireActivity().application as SupermarketApplication).database.DAOPurchaseHistory()
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.historyRecyclerView)
        val emptyTextView: TextView = view.findViewById(R.id.emptyHistoryTextView)


        historyAdapter = HistoryAdapter { purchaseHistory ->
            //κουμπί αγορά πάλι
            viewModel.reAddToCart(purchaseHistory)
            Toast.makeText(requireContext(), "Τα προϊόντα προστέθηκαν στο καλάθι!", Toast.LENGTH_SHORT).show()
        }
        recyclerView.adapter = historyAdapter

        // Παρακολουθηση του ιστορικού από το ViewModel
        lifecycleScope.launch {
            viewModel.purchaseHistory.collect { historyList ->
                if (historyList.isEmpty()) {
                    emptyTextView.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                } else {
                    emptyTextView.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                    historyAdapter.submitList(historyList)
                }
            }
        }
    }
}