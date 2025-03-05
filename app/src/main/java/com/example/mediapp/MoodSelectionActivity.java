package com.example.mediapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MoodSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_selection);

        Button btnStressed = findViewById(R.id.btn_stressed);
        Button btnHappy = findViewById(R.id.btn_happy);
        Button btnSleepy = findViewById(R.id.btn_sleepy);

        btnStressed.setOnClickListener(v -> openMeditationSession("stressed"));
        btnHappy.setOnClickListener(v -> openMeditationSession("happy"));
        btnSleepy.setOnClickListener(v -> openMeditationSession("sleepy"));
    }

    private void openMeditationSession(String mood) {
        Intent intent = new Intent(this, AI_MeditationActivity.class);
        intent.putExtra("MOOD", mood);
        startActivity(intent);
    }
}
