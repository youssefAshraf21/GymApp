package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * UpdateCustomerActivity is responsible for handling the updating of an existing customer.
 * It provides a form pre-filled with the customer's current details and saves the updated information.
 */
public class UpdateCustomerActivity extends AppCompatActivity {

    // UI elements
    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText phoneEditText;
    private EditText initialDateEditText;
    private EditText endDateEditText;

    // Data
    private int customerPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_customer);

        // Initialize UI elements
        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        phoneEditText = findViewById(R.id.phone);
        initialDateEditText = findViewById(R.id.initial_date);
        endDateEditText = findViewById(R.id.end_date);
        ImageButton backButton = findViewById(R.id.back_button);

        // Get the customer's data from the intent
        Intent intent = getIntent();
        customerPosition = intent.getIntExtra("customer_position", -1);
        firstNameEditText.setText(intent.getStringExtra("first_name"));
        emailEditText.setText(intent.getStringExtra("email"));
        phoneEditText.setText(intent.getStringExtra("phone"));
        initialDateEditText.setText(intent.getStringExtra("initial_date"));
        endDateEditText.setText(intent.getStringExtra("end_date"));

        // Set a click listener for the back button to navigate to the previous screen
        backButton.setOnClickListener(v -> onBackPressed());

        // Set a click listener for the save button to handle the save action
        Button saveButton = findViewById(R.id.save_button);
        saveButton.setOnClickListener(v -> {
            // Check if the form is valid before saving
            if (isValid()) {
                // Create a new intent to return the result to the main activity
                Intent resultIntent = new Intent();
                resultIntent.putExtra("customer_position", customerPosition);
                resultIntent.putExtra("first_name", firstNameEditText.getText().toString().trim());
                resultIntent.putExtra("email", emailEditText.getText().toString().trim());
                resultIntent.putExtra("phone", phoneEditText.getText().toString().trim());
                resultIntent.putExtra("initial_date", initialDateEditText.getText().toString().trim());
                resultIntent.putExtra("end_date", endDateEditText.getText().toString().trim());
                setResult(RESULT_OK, resultIntent);
                finish(); // Close the activity
            } else {
                // Show a toast message if the form is invalid
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Checks if the input fields are valid.
     * @return true if all fields are filled, false otherwise.
     */
    private boolean isValid() {
        return !TextUtils.isEmpty(firstNameEditText.getText()) &&
               !TextUtils.isEmpty(emailEditText.getText()) &&
               !TextUtils.isEmpty(phoneEditText.getText()) &&
               !TextUtils.isEmpty(initialDateEditText.getText()) &&
               !TextUtils.isEmpty(endDateEditText.getText());
    }
}
