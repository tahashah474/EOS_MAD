package com.example.campuslostfound;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmNewPassword;
    Button btnUpdatePassword;
    TextView tvBackToLoginFromReset;
    DatabaseHelper databaseHelper;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);
        email = getIntent().getStringExtra("recovery_email");

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnUpdatePassword = findViewById(R.id.btnUpdatePassword);
        tvBackToLoginFromReset = findViewById(R.id.tvBackToLoginFromReset);

        btnUpdatePassword.setOnClickListener(v -> {
            String newPass = etNewPassword.getText().toString();
            String confirmPass = etConfirmNewPassword.getText().toString();

            if (newPass.isEmpty()) {
                etNewPassword.setError("Password cannot be empty");
            } else if (newPass.length() < 6) {
                etNewPassword.setError("Password must be at least 6 characters");
            } else if (confirmPass.isEmpty()) {
                etConfirmNewPassword.setError("Confirm password cannot be empty");
            } else if (!newPass.equals(confirmPass)) {
                etConfirmNewPassword.setError("Passwords do not match");
            } else if (email == null || email.isEmpty()) {
                Toast.makeText(this, "Session error. Please restart password recovery.", Toast.LENGTH_SHORT).show();
            } else {
                boolean updated = databaseHelper.updatePassword(email, newPass);
                if (updated) {
                    Toast.makeText(this, "Password updated successfully! Please login.", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
                    intent.putExtra("registered_email", email);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Failed to update password. Try again.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvBackToLoginFromReset.setOnClickListener(v -> finish());
    }
}
