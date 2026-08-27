package com.example.supermarketapp.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.supermarketapp.fragment.CartFragment
import com.example.supermarketapp.fragment.HistoryFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 2 // Δύο καρτέλες

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> CartFragment()      // το Καλάθι
            1 -> HistoryFragment()   //το Ιστορικό αγορών
            else -> throw IllegalStateException("Invalid position")
        }
    }
}