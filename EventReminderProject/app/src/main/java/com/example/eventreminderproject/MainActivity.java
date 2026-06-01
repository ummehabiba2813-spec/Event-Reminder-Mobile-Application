package com.example.eventreminderproject;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_NOTIFICATION = 1;
    Button addEventButton, viewEventButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Assuming this layout exists with the buttons

        // Check if user is logged in
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false); // Retrieve login state

        // If not logged in, redirect to LoginActivity
        if (!isLoggedIn) {
            Intent loginIntent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(loginIntent);
            finish(); // Close MainActivity so user can't go back
            return; // Prevent further code execution
        }

        // Initialize buttons
        addEventButton = findViewById(R.id.addEventButton);


        // Set up onClick listeners for both buttons
        addEventButton.setOnClickListener(v -> {
            // Navigate to Add Event Activity
            Intent intent = new Intent(MainActivity.this, AddEventActivity.class);
            startActivity(intent);
        });

        viewEventButton.setOnClickListener(v -> {
            // Navigate to View Event Activity
            Intent intent = new Intent(MainActivity.this, ViewEventActivity.class);
            startActivity(intent);
        });

        // Request notification permissions (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        REQUEST_CODE_NOTIFICATION);
            } else {
                proceedToNextActivity();
            }
        } else {
            proceedToNextActivity();
        }
    }

    private void proceedToNextActivity() {
        // Redirect to Main Activity with buttons (as we have added navigation buttons here)
        new Handler().postDelayed(() -> {
            Log.d("MainActivity", "Navigating to MainActivity with buttons visible");

            // Show the Main Activity screen with "Add Event" and "View Event" buttons
            // Nothing specific needed, as the buttons should already be displayed on this screen.
        }, 2000); // Delay for splash screen
    }

    // Handle the result of the permission request
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == REQUEST_CODE_NOTIFICATION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Notification permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Notification permission denied", Toast.LENGTH_SHORT).show();
            }
            proceedToNextActivity();
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
