package com.example.healthmateai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CalorieCalculatorActivity extends AppCompatActivity {

    EditText weightEdit, heightEdit, ageEdit, genderEdit;
    Button calculateButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calorie_calculator);

        weightEdit = findViewById(R.id.weightEditText);
        heightEdit = findViewById(R.id.heightEditText);
        ageEdit = findViewById(R.id.ageEditText);
        genderEdit = findViewById(R.id.genderEditText);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultTextView);

        calculateButton.setOnClickListener(v -> calculateCalories());
    }

    private void calculateCalories() {
        double weight = Double.parseDouble(weightEdit.getText().toString());
        double height = Double.parseDouble(heightEdit.getText().toString());
        int age = Integer.parseInt(ageEdit.getText().toString());
        String gender = genderEdit.getText().toString().toUpperCase();

        double bmr;
        if (gender.equals("M")) {
            bmr = 88.36 + (13.4 * weight) + (4.8 * height) - (5.7 * age);
        } else {
            bmr = 447.6 + (9.2 * weight) + (3.1 * height) - (4.3 * age);
        }

        resultText.setText("Your daily calorie needs: " + String.format("%.2f", bmr));
    }
}
