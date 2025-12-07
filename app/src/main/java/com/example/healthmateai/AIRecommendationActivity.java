package com.example.healthmateai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AIRecommendationActivity extends AppCompatActivity {

    Button generateButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_recommendation);

        generateButton = findViewById(R.id.generateButton);
        resultText = findViewById(R.id.aiResultTextView);

        generateButton.setOnClickListener(v -> generateAIRecommendations());
    }

    private void generateAIRecommendations() {
        // Placeholder logic for AI recommendations
        resultText.setText("Drink more water and walk 5000 steps today!");
        // Optional: connect to AI API
    }
}
