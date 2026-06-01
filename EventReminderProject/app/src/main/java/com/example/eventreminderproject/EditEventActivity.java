package com.example.eventreminderproject;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditEventActivity extends AppCompatActivity {

    private EditText editTitle, editDate, editTime, editDescription;
    private Button btnUpdate, btnDelete;
    private DatabaseHelper dbHelper;
    private int eventId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_event);

        // Initialize views
        editTitle = findViewById(R.id.editTitle);
        editDate = findViewById(R.id.editDate);
        editTime = findViewById(R.id.editTime);
        editDescription = findViewById(R.id.editDescription);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new DatabaseHelper(this);

        // Get event ID from the Intent
        eventId = getIntent().getIntExtra("eventId", -1);

        // If eventId is invalid, show a message and exit
        if (eventId == -1) {
            showToast("Invalid Event ID");
            finish();
            return;
        }

        // Load event details
        loadEventDetails();

        // Update event
        btnUpdate.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String date = editDate.getText().toString().trim();
            String time = editTime.getText().toString().trim();
            String description = editDescription.getText().toString().trim();

            if (validateInputs(title, date, time, description)) {
                boolean isUpdated = dbHelper.updateEvent(eventId, title, date, time, description);
                if (isUpdated) {
                    showToast("Event updated successfully");
                    finish(); // Close the activity
                } else {
                    showToast("Failed to update event");
                }
            }
        });

        // Delete event
        btnDelete.setOnClickListener(v -> {
            boolean isDeleted = dbHelper.deleteEvent(eventId);
            if (isDeleted) {
                showToast("Event deleted successfully");
                finish(); // Close the activity
            } else {
                showToast("Failed to delete event");
            }
        });
    }

    private void loadEventDetails() {
        Cursor cursor = dbHelper.getEventById(eventId);
        if (cursor != null) {
            try {
                // Validate that the column indexes are valid
                int titleIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_TITLE);
                int dateIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_DATE);
                int timeIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_TIME);
                int descriptionIndex = cursor.getColumnIndex(DatabaseHelper.COLUMN_DESCRIPTION);

                if (titleIndex != -1 && dateIndex != -1 && timeIndex != -1 && descriptionIndex != -1) {
                    String title = cursor.getString(titleIndex);
                    String date = cursor.getString(dateIndex);
                    String time = cursor.getString(timeIndex);
                    String description = cursor.getString(descriptionIndex);

                    // Populate the EditTexts with the event details
                    editTitle.setText(title);
                    editDate.setText(date);
                    editTime.setText(time);
                    editDescription.setText(description);
                } else {
                    showToast("One or more columns are missing");
                    finish();
                }
            } finally {
                cursor.close(); // Ensure the cursor is always closed
            }
        } else {
            showToast("Event not found");
            finish();
        }
    }

    private boolean validateInputs(String title, String date, String time, String description) {
        if (title.isEmpty()) {
            showToast("Title is required");
            return false;
        }
        if (date.isEmpty()) {
            showToast("Date is required");
            return false;
        }
        if (time.isEmpty()) {
            showToast("Time is required");
            return false;
        }
        if (description.isEmpty()) {
            showToast("Description is required");
            return false;
        }
        return true;
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
