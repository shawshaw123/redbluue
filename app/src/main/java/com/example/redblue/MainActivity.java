package com.example.redblue;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private View lightView;
    private Button colorCycleButton, startStopButton;

    private boolean isRunning = false;

    // Colors: Red, Yellow, Green
    private int[] colors = {Color.RED, Color.YELLOW, Color.GREEN, Color.YELLOW};
    private int currentIndex = 0; // start with red

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lightView = findViewById(R.id.lightView);
        colorCycleButton = findViewById(R.id.colorCycleButton);
        startStopButton = findViewById(R.id.startStopButton);

        // Button to cycle colors manually
        colorCycleButton.setOnClickListener(v -> {
            lightView.setBackgroundColor(colors[currentIndex]);
            currentIndex = (currentIndex + 1) % colors.length;
        });

        // Start/Stop button for auto cycling
        startStopButton.setOnClickListener(v -> {
            if (!isRunning) {
                isRunning = true;
                startStopButton.setText("End");
                currentIndex = 0;
                autoCycle();
            } else {
                isRunning = false;
                startStopButton.setText("Start");
            }
        });
    }

    private void autoCycle() {
        if (!isRunning) return;

        lightView.setBackgroundColor(colors[currentIndex]);
        currentIndex = (currentIndex + 1) % colors.length;

        // Auto-change every 1 second
        lightView.postDelayed(this::autoCycle, 1000);
    }
}
