package com.example.healthmateai;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class CoursesLibraryActivity extends AppCompatActivity {

    ListView coursesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses_library);

        coursesList = findViewById(R.id.coursesListView);

        String[] courses = {
                "Fitness 101",
                "Healthy Eating",
                "Yoga for Beginners",
                "Mental Wellness",
                "AI in Health"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, courses);
        coursesList.setAdapter(adapter);
    }
}
