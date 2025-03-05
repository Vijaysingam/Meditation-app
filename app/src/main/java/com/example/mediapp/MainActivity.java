package com.example.mediapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare Buttons
    Button btnGuided, btnBreathing, btnTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Initialize Buttons
        setContentView(R.layout.activity_main);
        Button btnPersonalized = findViewById(R.id.btn_personalized_meditation);
        btnPersonalized.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MoodSelectionActivity.class);
            startActivity(intent);
        });

        btnGuided = findViewById(R.id.btn_guided);
        btnBreathing = findViewById(R.id.btn_breathing);
        btnTimer = findViewById(R.id.btn_timer);

        // Button Click Listeners
        btnGuided.setOnClickListener(v -> {
            // Open Guided Meditations Activity
            Intent intent = new Intent(MainActivity.this, GuidedMeditationActivity.class);
            startActivity(intent);
        });

        btnBreathing.setOnClickListener(v -> {
            // Open Breathing Exercises Activity
            Intent intent = new Intent(MainActivity.this, BreathingExerciseActivity.class);
            startActivity(intent);
        });

        btnTimer.setOnClickListener(v -> {
            // Open Timer-Based Meditation Activity
            Intent intent = new Intent(MainActivity.this, TimerMeditationActivity.class);
            startActivity(intent);
        });
    }
}
