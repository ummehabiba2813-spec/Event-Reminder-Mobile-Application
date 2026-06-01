package com.example.eventreminderproject;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewEventActivity extends AppCompatActivity {

    Button editButton, deleteButton;
    TextView eventTitle, eventDate, eventTime, eventDescription;
    int eventId;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_event);

        // Initialize views
        eventTitle = findViewById(R.id.eventTitle);
        eventDate = findViewById(R.id.eventDate);
        eventTime = findViewById(R.id.eventTime);
        eventDescription = findViewById(R.id.eventDescription);
        editButton = findViewById(R.id.editButton);
        deleteButton = findViewById(R.id.deleteButton);
        databaseHelper = new DatabaseHelper(this);

        // Get the event ID passed through the Intent
        eventId = getIntent().getIntExtra("EVENT_ID", -1);

        // Log the event ID to verify
        Log.d("ViewEventActivity", "Received event ID: " + eventId);

        // Validate event ID
        if (eventId == -1) {
            Log.e("ViewEventActivity", "Invalid event ID received");
            Toast.makeText(this, "Invalid event ID", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Load event data
        loadEventData(eventId);

        // Edit button listener
        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(ViewEventActivity.this, EditEventActivity.class);
            intent.putExtra("EVENT_ID", eventId);
            startActivity(intent);
        });

        // Delete button listener
        deleteButton.setOnClickListener(v -> showDeleteConfirmationDialog());
    }

    private void loadEventData(int eventId) {
        // Log the event ID when querying the database
        Log.d("ViewEventActivity", "Loading event data for ID: " + eventId);

        Cursor cursor = databaseHelper.getEventById(eventId);
        if (cursor != null && cursor.moveToFirst()) {
            eventTitle.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TITLE)));
            eventDate.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_DATE)));
            eventTime.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_TIME)));
            eventDescription.setText(cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_DESCRIPTION)));
        } else {
            Toast.makeText(this, "Event not found", Toast.LENGTH_SHORT).show();
            Log.e("ViewEventActivity", "Event with ID " + eventId + " not found in database");
            finish();
        }

        if (cursor != null) {
            cursor.close();
        }
    }

    private void showDeleteConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Event")
                .setMessage("Are you sure you want to delete this event?")
                .setPositiveButton("Yes", (dialog, which) -> deleteEvent())
                .setNegativeButton("No", null)
                .show();
    }

    private void deleteEvent() {
        boolean isDeleted = databaseHelper.deleteEvent(eventId);
        if (isDeleted) {
            Toast.makeText(this, "Event deleted successfully", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity
        } else {
            Toast.makeText(this, "Failed to delete event", Toast.LENGTH_SHORT).show();
        }
    }
}
