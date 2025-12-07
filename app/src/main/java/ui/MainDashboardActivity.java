package com.example.healthmateai.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.healthmateai.R;

public class MainDashboardActivity extends AppCompatActivity {

    private Button calorieButton, habitButton, aiButton, coursesButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_dashboard);

        calorieButton = findViewById(R.id.calorieButton);
        habitButton = findViewById(R.id.habitButton);
        aiButton = findViewById(R.id.aiButton);
        coursesButton = findViewById(R.id.coursesButton);

        calorieButton.setOnClickListener(v -> startActivity(new Intent(this, CalorieCalculatorActivity.class)));
        habitButton.setOnClickListener(v -> startActivity(new Intent(this, HabitTrackerActivity.class)));
        aiButton.setOnClickListener(v -> startActivity(new Intent(this, AIRecommendationActivity.class)));
        coursesButton.setOnClickListener(v -> startActivity(new Intent(this, CoursesLibraryActivity.class)));
    }
}
