package com.example.eventreminderproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Button addEventButton = findViewById(R.id.addEventButton);


        // You can add any logic to show or hide the buttons based on the login status
        // Here, we assume they should be shown after login
        addEventButton.setVisibility(View.VISIBLE);


        // Set functionality for "Add Event" button
        addEventButton.setOnClickListener(v -> {
            Intent addEventIntent = new Intent(HomeActivity.this, AddEventActivity.class);
            startActivity(addEventIntent);
        });

        // Set functionality for "View Events" button

            }
}
