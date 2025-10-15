package com.example.sadecebiz;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class AnaActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ana);

        // Schedule daily love notes at 09:00
        DailyLoveNoteWorker.scheduleDailyAtNine(getApplicationContext());
    }
}
