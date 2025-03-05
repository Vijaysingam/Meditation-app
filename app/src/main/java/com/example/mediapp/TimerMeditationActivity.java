package com.example.mediapp;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class TimerMeditationActivity extends AppCompatActivity {

    private TextView timerTextView;
    private Button startButton, resetButton, setTimeButton;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning = false;
    private long timeLeftInMillis = 0; // Default 0 minutes
    private MediaPlayer mediaPlayer; // MediaPlayer for playing music

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer_meditation);

        timerTextView = findViewById(R.id.timerTextView);
        startButton = findViewById(R.id.startButton);
        resetButton = findViewById(R.id.resetButton);
        setTimeButton = findViewById(R.id.setTimeButton);

        // Initialize MediaPlayer with meditation music
        mediaPlayer = MediaPlayer.create(this, R.raw.meditation_music1);

        // Set initial timer text
        updateTimerText();

        // Start or Pause the timer
        startButton.setOnClickListener(v -> {
            if (isTimerRunning) {
                pauseTimer();
            } else {
                startTimer();
            }
        });

        // Reset the timer
        resetButton.setOnClickListener(v -> resetTimer());

        // Allow user to set a custom time
        setTimeButton.setOnClickListener(v -> openSetTimeDialog());
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                startButton.setText("Start");
                timerTextView.setText("Time's up!");

                // Play music when time is up
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
            }
        }.start();

        isTimerRunning = true;
        startButton.setText("Pause");
    }

    private void pauseTimer() {
        countDownTimer.cancel();
        isTimerRunning = false;
        startButton.setText("Start");
    }

    private void resetTimer() {
        timeLeftInMillis = 0; // Reset to 0 minutes by default
        updateTimerText();
        startButton.setText("Start");

        if (isTimerRunning) {
            countDownTimer.cancel();
            isTimerRunning = false;
        }

        // Stop music if playing
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            mediaPlayer.seekTo(0); // Reset to beginning
        }
    }

    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    private void openSetTimeDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Set Timer (in minutes)");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        builder.setView(input);

        builder.setPositiveButton("Set", new DialogInterface.OnClickListener() {
            @TargetApi(Build.VERSION_CODES.GINGERBREAD)
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String userInput = input.getText().toString();
                if (!userInput.isEmpty()) {
                    long minutes = Long.parseLong(userInput);
                    timeLeftInMillis = minutes * 60000; // Convert minutes to milliseconds
                    updateTimerText();
                }
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeFormatted = String.format("%02d:%02d", minutes, seconds);
        timerTextView.setText(timeFormatted);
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
