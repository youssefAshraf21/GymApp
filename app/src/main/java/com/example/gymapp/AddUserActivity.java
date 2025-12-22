package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * AddUserActivity is responsible for handling the creation of a new user.
 * It provides a form for entering the user's details and saves the new user to the list.
 * This activity is currently not in use and has been replaced by AddCustomerActivity.
 */
public class AddUserActivity extends AppCompatActivity {

    // UI elements
    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText phoneEditText;
    private EditText subscriptionDateEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_user);

        // Initialize UI elements
        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        phoneEditText = findViewById(R.id.phone);
        subscriptionDateEditText = findViewById(R.id.subscription_date);

        // Set a click listener for the save button to handle the save action
        Button saveButton = findViewById(R.id.save_button);
        saveButton.setOnClickListener(v -> {
            // Check if the form is valid before saving
            if (isValid()) {
                // Create a new intent to return the result to the main activity
                Intent resultIntent = new Intent();
                resultIntent.putExtra("first_name", firstNameEditText.getText().toString().trim());
                resultIntent.putExtra("email", emailEditText.getText().toString().trim());
                resultIntent.putExtra("password", passwordEditText.getText().toString().trim());
                resultIntent.putExtra("phone", phoneEditText.getText().toString().trim());
                resultIntent.putExtra("subscription_date", subscriptionDateEditText.getText().toString().trim());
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
               !TextUtils.isEmpty(passwordEditText.getText()) &&
               !TextUtils.isEmpty(phoneEditText.getText()) &&
               !TextUtils.isEmpty(subscriptionDateEditText.getText());
    }
}
