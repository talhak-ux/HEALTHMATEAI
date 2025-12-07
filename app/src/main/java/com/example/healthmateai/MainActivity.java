package com.example.healthmateai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private Button logoutButton;
    private TextView welcomeTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();
        logoutButton = findViewById(R.id.logoutButton);
        welcomeTextView = findViewById(R.id.welcomeTextView);

        FirebaseUser currentUser = mAuth.getCurrentUser();
        // Check if user is null, which should not happen if LoginActivity is working correctly,
        // but it's a good safeguard.
        if (currentUser == null) {
            // No user is signed in, so go back to login screen
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return; // Stop executing code in this activity
        }

        // Personalize the welcome message
        String userEmail = currentUser.getEmail();
        welcomeTextView.setText("Welcome, " + (userEmail != null ? userEmail : "User"));

        // Set up the logout button
        logoutButton.setOnClickListener(v -> {
            mAuth.signOut();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            // Clear the activity stack and start a new task for the LoginActivity
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish(); // Ensure this activity is finished
        });
    }
}
