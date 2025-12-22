package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * SplashActivity is the first screen that appears when the application is launched.
 * It displays a logo with a fade-in animation and then navigates to the appropriate screen.
 */
public class SplashActivity extends AppCompatActivity {

    // The duration of the splash screen in milliseconds
    private static final int SPLASH_TIMEOUT = 3000; // 3 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Initialize the logo and the splash animation
        ImageView logo = findViewById(R.id.logo);
        Animation splashAnimation = AnimationUtils.loadAnimation(this, R.anim.splash_animation);
        logo.startAnimation(splashAnimation);

        // Use a handler to delay the navigation to the next screen
        new Handler().postDelayed(() -> {
            // Check if an admin user is already logged in
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser == null) {
                // If no admin, go to the registration screen
                Intent intent = new Intent(SplashActivity.this, RegistrationActivity.class);
                startActivity(intent);
            } else {
                // If an admin exists, go to the main screen
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
            }
            finish(); // Close the activity
        }, SPLASH_TIMEOUT);
    }
}
