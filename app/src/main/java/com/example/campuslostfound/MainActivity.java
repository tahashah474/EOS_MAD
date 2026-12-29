package com.example.campuslostfound;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("CampusPrefs", MODE_PRIVATE);
            int userId = prefs.getInt("user_id", -1);

            Intent intent;
            if (userId != -1) {
                intent = new Intent(MainActivity.this, DashboardActivity.class);
            } else {
                intent = new Intent(MainActivity.this, WelcomeActivity.class);
            }

            startActivity(intent);
            finish();
        }, 2500);
    }
}
