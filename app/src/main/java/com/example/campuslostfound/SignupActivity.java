package com.example.campuslostfound;

import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    EditText etFullName, etSignupEmail, etSignupPassword, etConfirmPassword;
    Button btnSignup;
    TextView tvGoToLogin;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);

        etFullName = findViewById(R.id.etFullName);
        etSignupEmail = findViewById(R.id.etSignupEmail);
        etSignupPassword = findViewById(R.id.etSignupPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        btnSignup.setOnClickListener(v -> {
            String name = etFullName.getText().toString().trim();
            String email = etSignupEmail.getText().toString().trim();
            String password = etSignupPassword.getText().toString();
            String confirmPassword = etConfirmPassword.getText().toString();

            if (name.isEmpty()) {
                etFullName.setError("Name cannot be empty");
            } else if (email.isEmpty()) {
                etSignupEmail.setError("Email cannot be empty");
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etSignupEmail.setError("Enter a valid email address");
            } else if (password.isEmpty()) {
                etSignupPassword.setError("Password cannot be empty");
            } else if (password.length() < 6) {
                etSignupPassword.setError("Password must be at least 6 characters");
            } else if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Confirm password cannot be empty");
            } else if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
            } else if (databaseHelper.checkEmailExists(email)) {
                Toast.makeText(this, "An account with this email already exists", Toast.LENGTH_LONG).show();
            } else {
                boolean success = databaseHelper.registerUser(name, email, password);
                if (success) {
                    Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                    intent.putExtra("registered_email", email);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvGoToLogin.setOnClickListener(v -> {
            startActivity(new Intent(SignupActivity.this, LoginActivity.class));
            finish();
        });
    }
}
