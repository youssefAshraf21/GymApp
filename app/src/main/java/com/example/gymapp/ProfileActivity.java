package com.example.gymapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.gymapp.model.User;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        String userEmail = getIntent().getStringExtra("USER_EMAIL");
        User currentUser = LoginActivity.findUserByEmail(userEmail);

        if (currentUser != null) {
            TextView nameTextView = findViewById(R.id.profile_name);
            TextView emailTextView = findViewById(R.id.profile_email);

            nameTextView.setText(currentUser.getFirstName());
            emailTextView.setText(currentUser.getEmail());
        }

        ImageButton backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> onBackPressed());
    }
}
