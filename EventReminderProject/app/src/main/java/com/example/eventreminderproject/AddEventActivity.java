package com.example.eventreminderproject;

import android.content.Intent;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.Calendar;

public class AddEventActivity extends AppCompatActivity {

    EditText titleField, dateField, timeField, descriptionField;
    Button saveEventButton;
    DatabaseHelper databaseHelper;

    private static final int NOTIFICATION_PERMISSION_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        titleField = findViewById(R.id.title);
        dateField = findViewById(R.id.date);
        timeField = findViewById(R.id.time);
        descriptionField = findViewById(R.id.description);
        saveEventButton = findViewById(R.id.saveEventButton);
        databaseHelper = new DatabaseHelper(this);

        // Request notification permission for Android 13+ (API 33+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_PERMISSION_CODE);
            }
        }

        saveEventButton.setOnClickListener(view -> {
            String title = titleField.getText().toString().trim();
            String date = dateField.getText().toString().trim();
            String time = timeField.getText().toString().trim();
            String description = descriptionField.getText().toString().trim();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(date) || TextUtils.isEmpty(time) || TextUtils.isEmpty(description)) {
                Toast.makeText(AddEventActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isValidDateFormat(date) || !isValidTimeFormat(time)) {
                Toast.makeText(AddEventActivity.this, "Invalid date or time format", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                String[] dateParts = date.split("-");
                String[] timeParts = time.split(":");

                int year = Integer.parseInt(dateParts[0]);
                int month = Integer.parseInt(dateParts[1]) - 1; // Calendar months are 0-based
                int day = Integer.parseInt(dateParts[2]);
                int hour = Integer.parseInt(timeParts[0]);
                int minute = Integer.parseInt(timeParts[1]);

                Calendar calendar = Calendar.getInstance();
                calendar.set(year, month, day, hour, minute, 0);

                // Insert data into the database (modified insertEvent method)
                int eventId = databaseHelper.insertEvent(title, date, time, description);

                if (eventId != -1) {
                    Toast.makeText(AddEventActivity.this, "Event Added Successfully", Toast.LENGTH_SHORT).show();
                    sendEmail(title, date, time, description);

                    Intent intent = new Intent(AddEventActivity.this, ViewEventActivity.class);
                    intent.putExtra("EVENT_ID", eventId);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(AddEventActivity.this, "Failed to Add Event", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Log.e("AddEventActivity", "Error: " + e.getMessage());
                Toast.makeText(AddEventActivity.this, "Error adding event", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isValidDateFormat(String date) {
        String[] parts = date.split("-");
        if (parts.length != 3) return false;

        try {
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);
            return month >= 1 && month <= 12 && day >= 1 && day <= 31;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidTimeFormat(String time) {
        String[] parts = time.split(":");
        if (parts.length != 2) return false;

        try {
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);
            return hour >= 0 && hour < 24 && minute >= 0 && minute < 60;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void sendEmail(String title, String date, String time, String description) {
        // Implement email sending logic if not already present
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Notification permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Notification permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
