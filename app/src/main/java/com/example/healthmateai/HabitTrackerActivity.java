package com.example.healthmateai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HabitTrackerActivity extends AppCompatActivity {

    EditText waterEdit, sleepEdit, stepsEdit;
    Button saveButton;
    TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_tracker);

        waterEdit = findViewById(R.id.waterEditText);
        sleepEdit = findViewById(R.id.sleepEditText);
        stepsEdit = findViewById(R.id.stepsEditText);
        saveButton = findViewById(R.id.saveHabitButton);
        statusText = findViewById(R.id.habitStatusTextView);

        saveButton.setOnClickListener(v -> saveHabits());
    }

    private void saveHabits() {
        String water = waterEdit.getText().toString();
        String sleep = sleepEdit.getText().toString();
        String steps = stepsEdit.getText().toString();

        statusText.setText("Saved: " + water + "L water, " + sleep + "h sleep, " + steps + " steps");
        // Optional: save to Firebase Firestore
    }
}
