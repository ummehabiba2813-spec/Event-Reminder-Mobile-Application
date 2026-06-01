package com.example.eventreminderproject;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class NotificationReceiver extends BroadcastReceiver {

    private static final String TAG = "NotificationReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        // Retrieve event details
        String title = intent.getStringExtra("title");
        String date = intent.getStringExtra("date");
        String time = intent.getStringExtra("time");
        String description = intent.getStringExtra("description");

        // Log event details for debugging
        Log.d(TAG, "onReceive: Reminder triggered for " + title + " on " + date + " at " + time);

        // Check for missing data to prevent crashes
        if (title == null || date == null || time == null || description == null) {
            Log.e(TAG, "onReceive: Missing event data. Notification not sent.");
            return;
        }

        // Create and display the notification (implement as per your requirement)
        NotificationHelper.displayNotification(context, title, date, time, description);
    }
}
