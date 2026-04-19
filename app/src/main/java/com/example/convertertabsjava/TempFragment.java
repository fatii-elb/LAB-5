/*
 * ConverterTabsJava - Unit Conversion Application
 *
 * File: TempFragment.java
 * Description: Fragment for Celsius ↔ Fahrenheit temperature conversion.
 *              Provides user interface and conversion logic for temperature values.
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
 * TempFragment - Temperature Conversion Fragment
 *
 * Responsibilities:
 * - Displays temperature conversion interface (Celsius ↔ Fahrenheit)
 * - Handles user input for temperature values
 * - Manages conversion direction selection (C→F or F→C)
 * - Performs temperature calculations
 * - Displays conversion results with proper formatting
 *
 * UI Components:
 * - RadioGroup (rgTemp): Selection between C→F and F→C
 * - EditText (etTempInput): Input field for temperature value
 * - Button (btnConvertTemp): Trigger for conversion calculation
 * - TextView (tvTempResult): Display for conversion result
 *
 * Conversion Formulas:
 * - Celsius to Fahrenheit: °F = (°C × 1.8) + 32
 * - Fahrenheit to Celsius: °C = (°F - 32) ÷ 1.8
 *
 * @author Developer Name
 * @version 1.0
 */
public class TempFragment extends Fragment {

    // ============================================
    // UI Component Variables
    // ============================================

    /** RadioGroup for selecting conversion direction (C→F or F→C) */
    private RadioGroup rgTemp;

    /** RadioButton for Celsius to Fahrenheit conversion */
    private RadioButton rbCtoF;

    /** RadioButton for Fahrenheit to Celsius conversion */
    private RadioButton rbFtoC;

    /** EditText for user input of temperature value */
    private EditText etTempInput;

    /** Button to trigger the conversion calculation */
    private Button btnConvertTemp;

    /** TextView to display the conversion result */
    private TextView tvTempResult;

    // ============================================
    // Fragment Lifecycle
    // ============================================

    /**
     * onCreateView - Called when the fragment's view is created
     *
     * Initializes the UI components and sets up:
     * - Layout inflation from fragment_temp.xml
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

        // Convert fragment_temp.xml into a View object
        View view = inflater.inflate(R.layout.fragment_temp, container, false);

        // ============================================
        // Step 2: Get references to UI components
        // ============================================

        // RadioGroup for conversion direction selection
        rgTemp = view.findViewById(R.id.rgTemp);

        // RadioButton for C→F option
        rbCtoF = view.findViewById(R.id.rbCtoF);

        // RadioButton for F→C option
        rbFtoC = view.findViewById(R.id.rbFtoC);

        // EditText for temperature input
        etTempInput = view.findViewById(R.id.etTempInput);

        // Button to trigger conversion
        btnConvertTemp = view.findViewById(R.id.btnConvertTemp);

        // TextView to display result
        tvTempResult = view.findViewById(R.id.tvTempResult);

        // ============================================
        // Step 3: Set up button click listener
        // ============================================

        // Handle button click to perform conversion
        btnConvertTemp.setOnClickListener(v -> handleConversion());

        // Return the configured view
        return view;
    }

    // ============================================
    // Conversion Logic
    // ============================================

    /**
     * handleConversion - Performs the temperature conversion calculation
     *
     * Process:
     * 1. Gets the input value from EditText
     * 2. Validates that input is not empty
     * 3. Parses the input string to a decimal number
     * 4. Checks which conversion direction is selected
     * 5. Applies the appropriate conversion formula
     * 6. Formats the result to 2 decimal places
     * 7. Displays the result in tvTempResult
     *
     * Conversion formulas used:
     * - C to F: result = (value × 1.8) + 32
     * - F to C: result = (value - 32) ÷ 1.8
     */
    private void handleConversion() {

        // ============================================
        // Step 1: Get and validate input
        // ============================================

        // Get the text from the input field and convert to String
        String input = etTempInput.getText().toString().trim();

        // Check if input is empty
        if (TextUtils.isEmpty(input)) {
            // Show error message to user
            Toast.makeText(
                    getContext(),
                    "Please enter a temperature value",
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
            if (rbCtoF.isChecked()) {
                // Celsius to Fahrenheit conversion
                result = convertCelsiusToFahrenheit(inputValue);
            } else {
                // Fahrenheit to Celsius conversion
                result = convertFahrenheitToCelsius(inputValue);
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
     * convertCelsiusToFahrenheit - Converts temperature from Celsius to Fahrenheit
     *
     * Formula: °F = (°C × 1.8) + 32
     *
     * Explanation:
     * - Celsius and Fahrenheit have different scales
     * - Water freezes at 0°C = 32°F
     * - Water boils at 100°C = 212°F
     * - The ratio between scales is 1.8 (or 9/5)
     * - The offset is 32°F
     *
     * Examples:
     * - 0°C = 32°F (water freezes)
     * - 20°C = 68°F (room temperature)
     * - 100°C = 212°F (water boils)
     *
     * @param celsius - Temperature in Celsius
     * @return Temperature in Fahrenheit
     */
    private double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    /**
     * convertFahrenheitToCelsius - Converts temperature from Fahrenheit to Celsius
     *
     * Formula: °C = (°F - 32) ÷ 1.8
     *
     * This is the reverse of the Celsius to Fahrenheit formula.
     *
     * Examples:
     * - 32°F = 0°C (water freezes)
     * - 68°F = 20°C (room temperature)
     * - 212°F = 100°C (water boils)
     *
     * @param fahrenheit - Temperature in Fahrenheit
     * @return Temperature in Celsius
     */
    private double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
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
     *   • Example: 25.555 becomes "25.56" (rounded)
     *
     * @param result - The calculated result value
     */
    private void displayResult(double result) {
        // Format result to 2 decimal places (e.g., 77.50)
        String formattedResult = String.format("%.2f", result);

        // Display in the result TextView
        tvTempResult.setText(formattedResult);
    }
}