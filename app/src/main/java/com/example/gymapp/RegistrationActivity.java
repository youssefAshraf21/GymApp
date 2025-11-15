package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.model.User;

import java.util.regex.Pattern;

public class RegistrationActivity extends AppCompatActivity {

    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;

    // Regex patterns
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]{4,}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@gmail\\.com$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        Button submitButton = findViewById(R.id.submit_button);
        Button loginButton = findViewById(R.id.login_button);

        // Add text watchers to remove spaces automatically
        addSpaceRemover(firstNameEditText);
        addSpaceRemover(emailEditText);
        addSpaceRemover(passwordEditText);

        submitButton.setOnClickListener(v -> {
            String firstName = firstNameEditText.getText().toString();
            String email = emailEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (isValid(firstName, email, password)) {
                // Register the admin user
                LoginActivity.getUsers().add(new User(firstName, email, password, "", ""));
                Toast.makeText(RegistrationActivity.this, "Admin registered successfully", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegistrationActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        loginButton.setOnClickListener(v -> {
            Intent intent = new Intent(RegistrationActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }

    private boolean isValid(String firstName, String email, String password) {
        if (!USERNAME_PATTERN.matcher(firstName).matches()) {
            firstNameEditText.setError("Username must be at least 4 characters and contain no spaces.");
            return false;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            emailEditText.setError("Email must end with @sth.com and contain no spaces.");
            return false;
        }

        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            passwordEditText.setError("Password must be at least 8 characters and include 1 uppercase, 1 lowercase, 1 number, and 1 special character.");
            return false;
        }

        return true;
    }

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
