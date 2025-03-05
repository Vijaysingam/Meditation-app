package com.example.mediapp;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BreathingExerciseActivity extends AppCompatActivity {

    private View breathingCircle;
    private MediaPlayer mediaPlayer;
    private Button btnPlayMusic;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breathing_exercise);

        // Initialize UI elements
        breathingCircle = findViewById(R.id.breathing_circle);
        btnPlayMusic = findViewById(R.id.btn_toggle_music);

        // Set up breathing animation
        setupBreathingAnimation();

        // Initialize MediaPlayer
        mediaPlayer = MediaPlayer.create(this, R.raw.meditation_music);

        // Set up play/pause music button
        btnPlayMusic.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                btnPlayMusic.setText("Play Music");
            } else {
                mediaPlayer.start();
                btnPlayMusic.setText("Pause Music");
            }
        });
    }

    private void setupBreathingAnimation() {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(breathingCircle, "scaleX", 1f, 1.5f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(breathingCircle, "scaleY", 1f, 1.5f);

        scaleX.setDuration(3000);
        scaleY.setDuration(3000);

        scaleX.setRepeatCount(ValueAnimator.INFINITE);
        scaleY.setRepeatCount(ValueAnimator.INFINITE);

        scaleX.setRepeatMode(ValueAnimator.REVERSE);
        scaleY.setRepeatMode(ValueAnimator.REVERSE);

        scaleX.start();
        scaleY.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
