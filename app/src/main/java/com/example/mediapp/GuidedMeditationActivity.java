package com.example.mediapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GuidedMeditationActivity extends AppCompatActivity {

    // Meditation titles
    String[] guidedMeditations = {
            "Stress Relief Meditation",
            "Sleep Meditation",
            "Focus & Concentration"
    };

    // UI components
    ListView meditationListView;
    RelativeLayout backgroundLayout;
    TextView meditationText;
    Button playPauseButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guided_meditation);

        // Initialize views
        meditationListView = findViewById(R.id.meditationListView);
        backgroundLayout = findViewById(R.id.guidedBackground);
        playPauseButton = findViewById(R.id.btnPlayPause);
        meditationText = findViewById(R.id.meditationText);

        // Set up ListView adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                guidedMeditations
        );
        meditationListView.setAdapter(adapter);

        // List item click listener
        meditationListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedMeditation = guidedMeditations[position];
                Toast.makeText(GuidedMeditationActivity.this,
                        "Selected: " + selectedMeditation, Toast.LENGTH_SHORT).show();

                // Load background and text based on selection
                switch (position) {
                    case 0: // Stress Relief Meditation
                        loadMeditation(R.drawable.stress_relief_background,
                                "Breathe deeply and let go of all your worries.\n" +
                                        "Focus on your breath as it flows gently in and out.\n" +
                                        "Release any tension and embrace calmness.");
                        meditationText.setTextColor(getResources().getColor(R.color.black)); // Black text for light background
                        break;

                    case 1: // Sleep Meditation
                        loadMeditation(R.drawable.sleep_background,
                                "Relax your body completely.\n" +
                                        "Allow yourself to drift into a peaceful and restful sleep.");
                        meditationText.setTextColor(getResources().getColor(R.color.white)); // White text for dark background
                        break;

                    case 2: // Focus & Concentration
                        loadMeditation(R.drawable.focus_background,
                                "Clear your mind and concentrate on your goals.\n" +
                                        "Let distractions fade away and focus on the present moment.");
                        meditationText.setTextColor(getResources().getColor(R.color.black)); // Black text for light background
                        break;
                }
            }
        });

        // Disable Play/Pause button as no audio is included
        playPauseButton.setVisibility(View.GONE);
    }

    // Load selected meditation with background and text only
    private void loadMeditation(int backgroundResId, String textContent) {
        // Update background and text
        backgroundLayout.setBackgroundResource(backgroundResId);
        meditationText.setText(textContent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}

