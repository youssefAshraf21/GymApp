package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateUserActivity extends AppCompatActivity {

    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText phoneEditText;
    private EditText subscriptionDateEditText;
    private int userPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_user);

        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        phoneEditText = findViewById(R.id.phone);
        subscriptionDateEditText = findViewById(R.id.subscription_date);

        // Get user data from intent
        Intent intent = getIntent();
        userPosition = intent.getIntExtra("user_position", -1);
        firstNameEditText.setText(intent.getStringExtra("first_name"));
        emailEditText.setText(intent.getStringExtra("email"));
        passwordEditText.setText(intent.getStringExtra("password"));
        phoneEditText.setText(intent.getStringExtra("phone"));
        subscriptionDateEditText.setText(intent.getStringExtra("subscription_date"));

        Button saveButton = findViewById(R.id.save_button);
        saveButton.setOnClickListener(v -> {
            if (isValid()) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("user_position", userPosition);
                resultIntent.putExtra("first_name", firstNameEditText.getText().toString().trim());
                resultIntent.putExtra("email", emailEditText.getText().toString().trim());
                resultIntent.putExtra("password", passwordEditText.getText().toString().trim());
                resultIntent.putExtra("phone", phoneEditText.getText().toString().trim());
                resultIntent.putExtra("subscription_date", subscriptionDateEditText.getText().toString().trim());
                setResult(RESULT_OK, resultIntent);
                finish();
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isValid() {
        return !TextUtils.isEmpty(firstNameEditText.getText()) &&
               !TextUtils.isEmpty(emailEditText.getText()) &&
               !TextUtils.isEmpty(passwordEditText.getText()) &&
               !TextUtils.isEmpty(phoneEditText.getText()) &&
               !TextUtils.isEmpty(subscriptionDateEditText.getText());
    }
}
