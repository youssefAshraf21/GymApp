package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddCustomerActivity extends AppCompatActivity {

    private EditText firstNameEditText;
    private EditText emailEditText;
    private EditText phoneEditText;
    private EditText initialDateEditText;
    private EditText endDateEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_customer);

        firstNameEditText = findViewById(R.id.first_name);
        emailEditText = findViewById(R.id.email);
        phoneEditText = findViewById(R.id.phone);
        initialDateEditText = findViewById(R.id.initial_date);
        endDateEditText = findViewById(R.id.end_date);
        ImageButton backButton = findViewById(R.id.back_button);

        // Set initial date to today's date
        initialDateEditText.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()));

        backButton.setOnClickListener(v -> onBackPressed());

        Button saveButton = findViewById(R.id.save_button);
        saveButton.setOnClickListener(v -> {
            if (isValid()) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("first_name", firstNameEditText.getText().toString().trim());
                resultIntent.putExtra("email", emailEditText.getText().toString().trim());
                resultIntent.putExtra("phone", phoneEditText.getText().toString().trim());
                resultIntent.putExtra("initial_date", initialDateEditText.getText().toString().trim());
                resultIntent.putExtra("end_date", endDateEditText.getText().toString().trim());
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
               !TextUtils.isEmpty(phoneEditText.getText()) &&
               !TextUtils.isEmpty(initialDateEditText.getText()) &&
               !TextUtils.isEmpty(endDateEditText.getText());
    }
}
