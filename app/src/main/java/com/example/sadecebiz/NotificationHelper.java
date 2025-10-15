package com.example.sadecebiz;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

public final class NotificationHelper {
    public static final String DAILY_NOTES_CHANNEL_ID = "daily_notes_channel";

    private NotificationHelper() {}

    public static void ensureDailyNotesChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            if (manager == null) return;

            CharSequence name = context.getString(R.string.channel_daily_notes_name);
            String description = context.getString(R.string.channel_daily_notes_description);
            int importance = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel channel = new NotificationChannel(DAILY_NOTES_CHANNEL_ID, name, importance);
            channel.setDescription(description);
            manager.createNotificationChannel(channel);
        }
    }
}
