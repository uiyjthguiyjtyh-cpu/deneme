package com.example.sadecebiz;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.util.Calendar;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class DailyLoveNoteWorker extends Worker {

    public static final String UNIQUE_WORK_NAME = "daily_love_notes";

    private static final String[] LOVE_NOTES = new String[]{
            "Günün seninle başlasın, kalbim hep sende.",
            "Birlikte her gün biraz daha güzelleşiyor.",
            "Sen benim en güzel alışkanlığımsın.",
            "Gülüşün günümü aydınlatır.",
            "İyi ki varsın, iyi ki benimlesin."
    };

    public DailyLoveNoteWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        NotificationHelper.ensureDailyNotesChannel(getApplicationContext());

        String note = pickRandomNote();

        Notification notification = new NotificationCompat.Builder(
                getApplicationContext(),
                NotificationHelper.DAILY_NOTES_CHANNEL_ID
        )
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(getApplicationContext().getString(R.string.daily_note_title))
                .setContentText(note)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(note))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .build();

        NotificationManager manager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            manager.notify((int) System.currentTimeMillis(), notification);
        }
        return Result.success();
    }

    private String pickRandomNote() {
        Random random = new Random();
        return LOVE_NOTES[random.nextInt(LOVE_NOTES.length)];
    }

    public static void scheduleDailyAtNine(Context context) {
        long initialDelay = computeInitialDelayToNineAM();

        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                .build();

        PeriodicWorkRequest request = new PeriodicWorkRequest.Builder(
                DailyLoveNoteWorker.class,
                24, TimeUnit.HOURS
        )
                .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
                .setConstraints(constraints)
                .build();

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request
        );
    }

    private static long computeInitialDelayToNineAM() {
        Calendar now = Calendar.getInstance();
        Calendar nextRun = Calendar.getInstance();
        nextRun.set(Calendar.HOUR_OF_DAY, 9);
        nextRun.set(Calendar.MINUTE, 0);
        nextRun.set(Calendar.SECOND, 0);
        nextRun.set(Calendar.MILLISECOND, 0);

        if (!nextRun.after(now)) {
            nextRun.add(Calendar.DAY_OF_MONTH, 1);
        }
        return nextRun.getTimeInMillis() - now.getTimeInMillis();
    }
}
