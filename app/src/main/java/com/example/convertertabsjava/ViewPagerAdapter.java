/*
 * ConverterTabsJava - Unit Conversion Application
 *
 * File: ViewPagerAdapter.java
 * Description: Adapter that manages fragment instances for ViewPager2 navigation.
 *              Provides the appropriate fragment (Temperature or Distance) based on
 *              the selected tab position.
 *
 * Author: Your Name / Organization
 * Created: 2024
 * Last Modified: April 2026
 *
 * License: MIT License
 */

package com.example.convertertabsjava;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * ViewPagerAdapter - Fragment state adapter for ViewPager2
 *
 * Responsibilities:
 * - Manages the creation and display of fragments in ViewPager2
 * - Provides the correct fragment instance based on tab position
 * - Maintains the state of fragments during navigation
 *
 * Fragment Mapping:
 * - Position 0: TempFragment (Temperature converter)
 * - Position 1: DistanceFragment (Distance converter)
 *
 * Design Pattern: Adapter Pattern
 * - Converts ViewPager2 interface to Fragment interface
 * - Acts as a bridge between ViewPager2 and Fragment system
 *
 * @author Developer Name
 * @version 1.0
 */
public class ViewPagerAdapter extends FragmentStateAdapter {

    // ============================================
    // Constructor
    // ============================================

    /**
     * ViewPagerAdapter - Constructor
     *
     * Initializes the adapter with a reference to the parent FragmentActivity.
     * This is required by FragmentStateAdapter to manage fragment transactions.
     *
     * @param fragmentActivity - The parent activity that hosts the ViewPager2
     *                          Cannot be null (marked with @NonNull)
     */
    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    // ============================================
    // Fragment Creation
    // ============================================

    /**
     * createFragment - Creates and returns the appropriate fragment for a given position
     *
     * Called by ViewPager2 when a new page needs to be displayed.
     * This method determines which converter fragment to show based on the tab position.
     *
     * Fragment Selection Logic:
     * - Position 0 → Temperature converter (°C ↔ °F)
     * - Position 1 → Distance converter (KM ↔ Miles)
     *
     * @param position - The position of the tab/fragment to create
     *                  0 = First tab (Temperature)
     *                  1 = Second tab (Distance)
     *
     * @return A new instance of the appropriate Fragment
     *         - TempFragment if position == 0
     *         - DistanceFragment if position == 1
     */
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Check which tab position is being accessed
        if (position == 0) {
            // First tab: Return Temperature converter fragment
            return new TempFragment();
        } else {
            // Second tab: Return Distance converter fragment
            return new DistanceFragment();
        }
    }

    // ============================================
    // Fragment Count
    // ============================================

    /**
     * getItemCount - Returns the total number of fragments/tabs
     *
     * ViewPager2 uses this method to determine how many pages should be available.
     * This also determines how many tabs will be displayed in the TabLayout.
     *
     * For this application:
     * - We have exactly 2 converters: Temperature and Distance
     * - Therefore, we return 2 (one for each tab)
     *
     * @return The total number of pages/tabs (always 2 in this app)
     *
     * Note: If you want to add more converters in the future, increase this number
     *       and add corresponding cases in createFragment()
     */
    @Override
    public int getItemCount() {
        // Total number of tabs/fragments: Temperature + Distance = 2
        return 2;
    }
}