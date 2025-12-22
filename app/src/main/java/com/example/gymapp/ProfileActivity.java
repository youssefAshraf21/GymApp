package com.example.gymapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.gymapp.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * ProfileActivity is responsible for displaying the administrator's profile information.
 * It retrieves the admin's details and displays them in a clean and readable format.
 */
public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Get the current user from Firebase
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        // If the user is found, display their information
        if (currentUser != null) {
            TextView nameTextView = findViewById(R.id.profile_name);
            TextView emailTextView = findViewById(R.id.profile_email);

            nameTextView.setText(currentUser.getDisplayName());
            emailTextView.setText(currentUser.getEmail());
        }

        // Set a click listener for the back button to navigate to the previous screen
        ImageButton backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> onBackPressed());
    }
}
