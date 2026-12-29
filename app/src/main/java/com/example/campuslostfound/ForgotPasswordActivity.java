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

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etRecoveryEmail;
    Button btnRecoverPassword;
    TextView tvBackToLogin;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);

        etRecoveryEmail = findViewById(R.id.etRecoveryEmail);
        btnRecoverPassword = findViewById(R.id.btnRecoverPassword);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnRecoverPassword.setOnClickListener(v -> {
            String email = etRecoveryEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etRecoveryEmail.setError("Email is required");
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etRecoveryEmail.setError("Enter a valid email");
            } else if (!databaseHelper.checkEmailExists(email)) {
                Toast.makeText(this, "No account found with this email address.", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Email verified. Proceed to reset password.", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
                intent.putExtra("recovery_email", email);
                startActivity(intent);
            }
        });

        tvBackToLogin.setOnClickListener(v -> {
            finish();
        });
    }
}
