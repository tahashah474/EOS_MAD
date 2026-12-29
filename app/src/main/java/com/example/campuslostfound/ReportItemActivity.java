package com.example.campuslostfound;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReportItemActivity extends AppCompatActivity {

    RadioGroup rgReportType;
    RadioButton rbLost;
    EditText etReportTitle, etReportCategory, etReportLocation, etReportDate, etReportDescription;
    Button btnSubmitReport;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_item);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);

        rgReportType = findViewById(R.id.rgReportType);
        rbLost = findViewById(R.id.rbLost);
        etReportTitle = findViewById(R.id.etReportTitle);
        etReportCategory = findViewById(R.id.etReportCategory);
        etReportLocation = findViewById(R.id.etReportLocation);
        etReportDate = findViewById(R.id.etReportDate);
        etReportDescription = findViewById(R.id.etReportDescription);
        btnSubmitReport = findViewById(R.id.btnSubmitReport);

        // Pre-fill today's date
        String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        etReportDate.setText(currentDate);

        btnSubmitReport.setOnClickListener(v -> {
            String title = etReportTitle.getText().toString().trim();
            String category = etReportCategory.getText().toString().trim();
            String location = etReportLocation.getText().toString().trim();
            String date = etReportDate.getText().toString().trim();
            String description = etReportDescription.getText().toString().trim();
            String type = rbLost.isChecked() ? "LOST" : "FOUND";

            if (title.isEmpty()) {
                etReportTitle.setError("Title is required");
            } else if (category.isEmpty()) {
                etReportCategory.setError("Category is required");
            } else if (location.isEmpty()) {
                etReportLocation.setError("Location is required");
            } else if (date.isEmpty()) {
                etReportDate.setError("Date is required");
            } else if (description.isEmpty()) {
                etReportDescription.setError("Description is required");
            } else {
                SharedPreferences prefs = getSharedPreferences("CampusPrefs", MODE_PRIVATE);
                int userId = prefs.getInt("user_id", 1);
                String userEmail = prefs.getString("user_email", "student@campus.edu");

                long id = databaseHelper.insertItem(title, description, category, location, date, userEmail, "OPEN", type, userId);
                if (id != -1) {
                    Toast.makeText(this, "Item reported successfully & saved in SQLite!", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to submit report. Try again.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
