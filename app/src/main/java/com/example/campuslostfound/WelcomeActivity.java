
package com.example.campuslostfound;
import android.widget.Toast;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    Button btnLogin, btnCreateAccount;
    TextView txtGuest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        btnLogin = findViewById(R.id.btnLogin);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        txtGuest = findViewById(R.id.txtGuest);

        // Navigate to Login
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
            startActivity(intent);
        });

        // Navigate to Signup
        btnCreateAccount.setOnClickListener(v -> {
            Intent intent = new Intent(WelcomeActivity.this, SignupActivity.class);
            startActivity(intent);
        });

        // Guest navigation will be connected when HomeActivity is created
        txtGuest.setOnClickListener(v -> {
            Toast.makeText(this, "Guest access will be available soon",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
