/*
 * ConverterTabsJava - Unit Conversion Application
 *
 * File: DistanceFragment.java
 * Description: Fragment for Kilometers ↔ Miles distance conversion.
 *              Provides user interface and conversion logic for distance values.
 *
 * Author: Developer Name / Organization
 * Created: 2024
 * Last Modified: April 2026
 *
 * License: MIT License
 */

package com.example.convertertabsjava;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * DistanceFragment - Distance Conversion Fragment
 *
 * Responsibilities:
 * - Displays distance conversion interface (Kilometers ↔ Miles)
 * - Handles user input for distance values
 * - Manages conversion direction selection (KM→Miles or Miles→KM)
 * - Performs distance calculations
 * - Displays conversion results with proper formatting
 *
 * UI Components:
 * - RadioGroup (rgDist): Selection between KM→Miles and Miles→KM
 * - EditText (etDistInput): Input field for distance value
 * - Button (btnConvertDist): Trigger for conversion calculation
 * - TextView (tvDistResult): Display for conversion result
 *
 * Conversion Factors:
 * - 1 Kilometer = 0.621371 Miles
 * - 1 Mile = 1.60934 Kilometers
 * - Simplified factor used: 0.6214 (rounded)
 *
 * Conversion Formulas:
 * - Kilometers to Miles: Miles = Kilometers × 0.6214
 * - Miles to Kilometers: Kilometers = Miles ÷ 0.6214
 *
 * @author Developer Name
 * @version 1.0
 */
public class DistanceFragment extends Fragment {

    // ============================================
    // UI Component Variables
    // ============================================

    /** RadioGroup for selecting conversion direction (KM→Miles or Miles→KM) */
    private RadioGroup rgDist;

    /** RadioButton for Kilometers to Miles conversion */
    private RadioButton rbKmToMiles;

    /** RadioButton for Miles to Kilometers conversion */
    private RadioButton rbMilesToKm;

    /** EditText for user input of distance value */
    private EditText etDistInput;

    /** Button to trigger the conversion calculation */
    private Button btnConvertDist;

    /** TextView to display the conversion result */
    private TextView tvDistResult;

    // ============================================
    // Conversion Constants
    // ============================================

    /** Conversion factor: 1 KM = 0.6214 Miles (rounded from 0.621371) */
    private static final double KM_TO_MILES_FACTOR = 0.6214;

    // ============================================
    // Fragment Lifecycle
    // ============================================

    /**
     * onCreateView - Called when the fragment's view is created
     *
     * Initializes the UI components and sets up:
     * - Layout inflation from fragment_distance.xml
     * - Component references from the layout
     * - Button click listener for conversion logic
     *
     * @param inflater - LayoutInflater to convert XML to Java objects
     * @param container - Parent ViewGroup for this fragment
     * @param savedInstanceState - Previously saved state (if any)
     *
     * @return The root View of this fragment's layout
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // ============================================
        // Step 1: Inflate the layout XML
        // ============================================

        // Convert fragment_distance.xml into a View object
        View view = inflater.inflate(R.layout.fragment_distance, container, false);

        // ============================================
        // Step 2: Get references to UI components
        // ============================================

        // RadioGroup for conversion direction selection
        rgDist = view.findViewById(R.id.rgDist);

        // RadioButton for KM→Miles option
        rbKmToMiles = view.findViewById(R.id.rbKmToMiles);

        // RadioButton for Miles→KM option
        rbMilesToKm = view.findViewById(R.id.rbMilesToKm);

        // EditText for distance input
        etDistInput = view.findViewById(R.id.etDistInput);

        // Button to trigger conversion
        btnConvertDist = view.findViewById(R.id.btnConvertDist);

        // TextView to display result
        tvDistResult = view.findViewById(R.id.tvDistResult);

        // ============================================
        // Step 3: Set up button click listener
        // ============================================

        // Handle button click to perform conversion
        btnConvertDist.setOnClickListener(v -> handleConversion());

        // Return the configured view
        return view;
    }

    // ============================================
    // Conversion Logic
    // ============================================

    /**
     * handleConversion - Performs the distance conversion calculation
     *
     * Process:
     * 1. Gets the input value from EditText
     * 2. Validates that input is not empty
     * 3. Parses the input string to a decimal number
     * 4. Checks which conversion direction is selected
     * 5. Applies the appropriate conversion formula
     * 6. Formats the result to 2 decimal places
     * 7. Displays the result in tvDistResult
     *
     * Conversion formulas used:
     * - KM to Miles: result = value × 0.6214
     * - Miles to KM: result = value ÷ 0.6214
     */
    private void handleConversion() {

        // ============================================
        // Step 1: Get and validate input
        // ============================================

        // Get the text from the input field and convert to String
        String input = etDistInput.getText().toString().trim();

        // Check if input is empty
        if (TextUtils.isEmpty(input)) {
            // Show error message to user
            Toast.makeText(
                    getContext(),
                    "Please enter a distance value",
                    Toast.LENGTH_SHORT
            ).show();
            return;  // Stop execution if input is invalid
        }

        // ============================================
        // Step 2: Parse input to decimal number
        // ============================================

        try {
            // Convert string to double (decimal number)
            double inputValue = Double.parseDouble(input);
            double result;

            // ============================================
            // Step 3: Determine conversion direction
            // ============================================

            // Check which radio button is selected
            if (rbKmToMiles.isChecked()) {
                // Kilometers to Miles conversion
                result = convertKilometersToMiles(inputValue);
            } else {
                // Miles to Kilometers conversion
                result = convertMilesToKilometers(inputValue);
            }

            // ============================================
            // Step 4: Display the result
            // ============================================

            // Format result to 2 decimal places and display
            displayResult(result);

        } catch (NumberFormatException e) {
            // Handle case where input is not a valid number
            Toast.makeText(
                    getContext(),
                    "Invalid input. Please enter a valid number",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // ============================================
    // Conversion Formulas
    // ============================================

    /**
     * convertKilometersToMiles - Converts distance from Kilometers to Miles
     *
     * Formula: Miles = Kilometers × 0.6214
     *
     * Explanation:
     * - 1 Kilometer = 0.621371 Miles (exact conversion factor)
     * - We use 0.6214 (rounded) for practical purposes
     * - The metric system (KM) is larger, so result is smaller
     *
     * Real-world Examples:
     * - 1 KM = 0.62 Miles
     * - 10 KM = 6.21 Miles
     * - 100 KM = 62.14 Miles (≈ 62 Miles)
     * - 160 KM ≈ 100 Miles (approximate highway distance)
     *
     * @param kilometers - Distance in Kilometers
     * @return Distance in Miles
     */
    private double convertKilometersToMiles(double kilometers) {
        return kilometers * KM_TO_MILES_FACTOR;
    }

    /**
     * convertMilesToKilometers - Converts distance from Miles to Kilometers
     *
     * Formula: Kilometers = Miles ÷ 0.6214
     *
     * This is the reverse of the Kilometers to Miles formula.
     * Dividing by 0.6214 is equivalent to multiplying by 1.60934 (the inverse).
     *
     * Real-world Examples:
     * - 1 Mile = 1.61 KM
     * - 10 Miles = 16.09 KM
     * - 100 Miles = 160.93 KM
     * - 100 Miles ≈ 160 KM (approximate highway distance)
     *
     * @param miles - Distance in Miles
     * @return Distance in Kilometers
     */
    private double convertMilesToKilometers(double miles) {
        return miles / KM_TO_MILES_FACTOR;
    }

    // ============================================
    // Result Display
    // ============================================

    /**
     * displayResult - Formats and displays the conversion result
     *
     * Formatting:
     * - String.format("%.2f", result)
     *   • %.2f = Format as floating point with 2 decimal places
     *   • Example: 62.141 becomes "62.14" (rounded)
     *
     * @param result - The calculated result value
     */
    private void displayResult(double result) {
        // Format result to 2 decimal places (e.g., 62.14)
        String formattedResult = String.format("%.2f", result);

        // Display in the result TextView
        tvDistResult.setText(formattedResult);
    }
}