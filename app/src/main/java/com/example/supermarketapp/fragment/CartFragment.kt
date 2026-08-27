package com.example.supermarketapp.fragment

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.supermarketapp.main.CategoryActivity
import com.example.supermarketapp.R
import com.example.supermarketapp.SupermarketApplication
import com.example.supermarketapp.adapter.CartAdapter
import com.example.supermarketapp.db.PurchaseHistory
import com.example.supermarketapp.model.CartManager
import com.example.supermarketapp.viewmodel.CartViewModel
import com.example.supermarketapp.viewmodel.CartViewModelFactory
import com.google.gson.Gson
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.*

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var cartAdapter: CartAdapter
    private lateinit var emptyCartTextView: TextView
    private lateinit var completePurchaseButton: Button
    private lateinit var cartRecyclerView: RecyclerView

    private val viewModel: CartViewModel by viewModels {
        CartViewModelFactory(
            (requireActivity().application as SupermarketApplication).database.DAOPurchaseHistory()
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        emptyCartTextView = view.findViewById(R.id.emptyCartTextView)
        completePurchaseButton = view.findViewById(R.id.completePurchaseButton)
        cartRecyclerView = view.findViewById(R.id.cartRecyclerView)

        setupRecyclerView()

        //αλλαγές στο καλάθι
        viewLifecycleOwner.lifecycleScope.launch {
            CartManager.cartStateFlow.collectLatest { cartItems ->
                cartAdapter.submitList(cartItems)

                if (cartItems.isEmpty()) {
                    emptyCartTextView.visibility = View.VISIBLE
                    cartRecyclerView.visibility = View.GONE
                    completePurchaseButton.isEnabled = false
                } else {
                    emptyCartTextView.visibility = View.GONE
                    cartRecyclerView.visibility = View.VISIBLE
                    completePurchaseButton.isEnabled = true
                }
            }
        }

        completePurchaseButton.setOnClickListener {
            savePurchaseToHistory()
        }
    }

    private fun setupRecyclerView() {
        //να πάρουμε το context με ασφάλεια
        val prefs = requireActivity().getSharedPreferences("app_prefs", AppCompatActivity.MODE_PRIVATE)
        val currentLang = prefs.getString("language", "el") ?: "el"

        cartAdapter = CartAdapter(currentLang) { cartItem, newQuantity ->
            CartManager.updateQuantity(cartItem, newQuantity)
        }

        cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        cartRecyclerView.adapter = cartAdapter
    }

    private fun savePurchaseToHistory() {
        val cartItems = CartManager.cartStateFlow.value
        if (cartItems.isEmpty()) {
            Toast.makeText(requireContext(), "Το καλάθι είναι άδειο!", Toast.LENGTH_SHORT).show()
            return
        }

        //συνολική τιμή
        val totalPrice = cartItems.sumOf { (it.product.price_per_item / 100.0) * it.quantity }

        // Μετατροπή  λίστας σε JSON
        val gson = Gson()
        val itemsJsonString = gson.toJson(cartItems)

        //Δημιουργία  αντικειμένου για αποθήκευση
        val purchaseToSave = PurchaseHistory(
            purchaseDate = Date(),
            itemsJson = itemsJsonString,
            totalPrice = totalPrice
        )

        //γράψουμε στη βάση δεδομένων
        viewModel.savePurchaseToHistory(purchaseToSave)

        //Καθαρισμός της μνήμη
        CartManager.clearCart()

        // Ενημερώση τον χρήστη
        Toast.makeText(requireContext(), "Η αγορά ολοκληρώθηκε με επιτυχία!", Toast.LENGTH_LONG).show()

        //Μεταφορά στην αρχική
        val intent = Intent(requireActivity(), CategoryActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        startActivity(intent)
        requireActivity().finish()
    }
}