

package com.example.convertertabsjava;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import androidx.appcompat.app.AlertDialog;

import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * MainActivity - Main entry point of the application
 *
 * Responsibilities:
 * - Manages the tab layout and ViewPager2 for fragment navigation
 * - Handles tab setup and naming
 * - Implements back button confirmation dialog
 * - Coordinates fragment switching between Temperature and Distance converters
 *
 * UI Components:
 * - TabLayout: Shows tabs for Temperature and Distance
 * - ViewPager2: Container that displays the active fragment
 * - ViewPagerAdapter: Manages which fragment is shown for each tab
 *
 * @author Developer Name
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity {

    // ============================================
    // UI Component Variables
    // ============================================

    /** TabLayout for displaying navigation tabs */
    private TabLayout tabLayout;

    /** ViewPager2 for swiping between fragments */
    private ViewPager2 viewPager;

    /** Adapter that provides fragments to the ViewPager2 */
    private ViewPagerAdapter adapter;

    // ============================================
    // Lifecycle Methods
    // ============================================

    /**
     * onCreate - Called when the activity is created
     *
     * Initializes the UI components and sets up:
     * - Fragment adapter for ViewPager2
     * - Tab titles and navigation
     *
     * @param savedInstanceState - Bundle containing the activity's previously saved state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the layout for this activity
        setContentView(R.layout.activity_main);

        // ============================================
        // Initialize UI Components
        // ============================================

        // Get references to UI elements from the layout
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        // ============================================
        // Set Up ViewPager2 with Adapter
        // ============================================

        // Create the adapter that provides fragments to ViewPager2
        adapter = new ViewPagerAdapter(this);

        // Attach the adapter to the ViewPager
        viewPager.setAdapter(adapter);

        // ============================================
        // Link TabLayout with ViewPager2
        // ============================================

        // Create a mediator to synchronize tab clicks with fragment changes
        // This ensures that clicking a tab switches to the corresponding fragment
        new TabLayoutMediator(
                tabLayout,
                viewPager,
                // Lambda function that sets the title for each tab based on position
                (tab, position) -> {
                    if (position == 0) {
                        tab.setText("Temperature");  // First tab: Temperature converter
                    } else {
                        tab.setText("Distance");     // Second tab: Distance converter
                    }
                }
        ).attach();  // Activate the mediator
    }

    // ============================================
    // Back Button & Navigation
    // ============================================

    /**
     * onBackPressed - Handles the back button press
     *
     * Shows a confirmation dialog asking the user if they want to exit the app.
     * Prevents accidental app closure by requiring user confirmation.
     *
     * User can:
     * - Click "Yes" to confirm and close the app
     * - Click "No" to cancel and stay in the app
     */
    @Override
    public void onBackPressed() {
        // Create and display a confirmation dialog
        new AlertDialog.Builder(this)
                .setTitle("Exit App")                          // Dialog title
                .setMessage("Do you really want to exit?")     // Dialog message
                .setPositiveButton(
                        "Yes",
                        (dialog, which) -> finish()            // Close app if Yes
                )
                .setNegativeButton(
                        "No",
                        null                                   // Do nothing if No
                )
                .setCancelable(false)                          // Force user to choose
                .show();                                       // Display the dialog
    }
}