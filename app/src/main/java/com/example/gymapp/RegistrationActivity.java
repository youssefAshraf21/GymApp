package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.model.User;
import com.google.firebase.auth.FirebaseAuth;

import java.util.regex.Pattern;

/**
 * RegistrationActivity is responsible for handling the registration of a new administrator.
 * It provides a form for entering the admin's details and validates them against a set of rules.
 */
public class RegistrationActivity extends AppCompatActivity {

    // UI elements
    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;

    // Firebase
    private FirebaseAuth mAuth;

    // Regex patterns for validation
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{4,}$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        // Initialize UI elements
        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        Button submitButton = findViewById(R.id.submit_button);
        Button loginButton = findViewById(R.id.login_button);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Add text watchers to automatically remove spaces from the input fields
        addSpaceRemover(firstNameEditText);
        addSpaceRemover(emailEditText);
        addSpaceRemover(passwordEditText);

        // Set a click listener for the submit button to handle the registration action
        submitButton.setOnClickListener(v -> {
            String firstName = firstNameEditText.getText().toString();
            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            // Check if the input is valid
            if (isValid(firstName, email, password)) {
                // Register the admin user with Firebase
                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this, task -> {
                            if (task.isSuccessful()) {
                                // Sign in success, update UI with the signed-in user's information
                                Toast.makeText(RegistrationActivity.this, "Admin registered successfully", Toast.LENGTH_SHORT).show();
                                // Navigate to the login screen
                                Intent intent = new Intent(RegistrationActivity.this, LoginActivity.class);
                                startActivity(intent);
                                finish(); // Close the activity
                            } else {
                                // If sign in fails, display a message to the user.
                                Toast.makeText(RegistrationActivity.this, "Authentication failed.",
                                        Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

        // Set a click listener for the login button to navigate to the login screen
        loginButton.setOnClickListener(v -> {
            Intent intent = new Intent(RegistrationActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Checks if the provided user details are valid based on the defined regex patterns.
     * @param firstName The first name to validate.
     * @param email The email to validate.
     * @param password The password to validate.
     * @return true if all fields are valid, false otherwise.
     */
    private boolean isValid(String firstName, String email, String password) {
        if (!USERNAME_PATTERN.matcher(firstName).matches()) {
            firstNameEditText.setError("Username must be at least 4 characters and contain no spaces.");
            return false;
        }

        // Use Android's standard email validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.setError("Please enter a valid email address.");
            return false;
        }

        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            passwordEditText.setError("Password must be at least 8 characters and include 1 uppercase, 1 lowercase, 1 number, and 1 special character.");
            return false;
        }

        return true;
    }

    /**
     * Adds a TextWatcher to the given EditText to automatically remove spaces from the input.
     * @param editText The EditText to add the space remover to.
     */
    private void addSpaceRemover(final EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String currentText = s.toString();
                if (currentText.contains(" ")) {
                    String newText = currentText.replace(" ", "");
                    editText.setText(newText);
                    editText.setSelection(newText.length());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
