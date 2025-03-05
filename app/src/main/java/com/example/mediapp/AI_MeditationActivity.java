package com.example.mediapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class AI_MeditationActivity extends AppCompatActivity {

    private TextToSpeech textToSpeech;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_meditation);

        TextView meditationText = findViewById(R.id.meditation_text);
        String mood = getIntent().getStringExtra("MOOD");

        // Generate meditation text based on mood
        assert mood != null;
        String meditationScript = generateMeditationBasedOnMood(mood);
        meditationText.setText(meditationScript);

        // Initialize Text-to-Speech (TTS)
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.US);
                textToSpeech.speak(meditationScript, TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });
    }

    private String generateMeditationBasedOnMood(String mood) {
        switch (mood) {
            case "stressed":
                return "Take a deep breath. Let go of all your worries. Imagine yourself surrounded by a warm, calming light. With each inhale, breathe in peace. With each exhale, release stress.";
            case "happy":
                return "Focus on the joy within you. Feel gratitude for the positive moments in your life. Imagine your happiness expanding with each breath, spreading light and positivity.";
            case "sleepy":
                return "Close your eyes and feel your body getting heavier. With each breath, sink deeper into relaxation. Imagine yourself floating on a soft cloud, drifting peacefully to sleep.";
            default:
                return "Find a quiet place. Take a slow, deep breath. Let yourself relax. Embrace the present moment.";
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
    }
}
