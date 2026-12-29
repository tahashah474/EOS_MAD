package com.example.campuslostfound;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ItemDetailsActivity extends AppCompatActivity {

    TextView tvDetailTitle, tvDetailTypeStatus, tvDetailCategory, tvDetailLocation, tvDetailDate, tvDetailDescription;
    Button btnContactReporter, btnMarkResolved;
    DatabaseHelper databaseHelper;
    int itemId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_details);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);

        tvDetailTitle = findViewById(R.id.tvDetailTitle);
        tvDetailTypeStatus = findViewById(R.id.tvDetailTypeStatus);
        tvDetailCategory = findViewById(R.id.tvDetailCategory);
        tvDetailLocation = findViewById(R.id.tvDetailLocation);
        tvDetailDate = findViewById(R.id.tvDetailDate);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        btnContactReporter = findViewById(R.id.btnContactReporter);
        btnMarkResolved = findViewById(R.id.btnMarkResolved);

        itemId = getIntent().getIntExtra("item_id", -1);
        String title = getIntent().getStringExtra("title");
        String category = getIntent().getStringExtra("category");
        String location = getIntent().getStringExtra("location");
        String date = getIntent().getStringExtra("date");
        String description = getIntent().getStringExtra("description");
        String type = getIntent().getStringExtra("type");
        String status = getIntent().getStringExtra("status");

        if (title != null) {
            tvDetailTitle.setText(title);
            tvDetailTypeStatus.setText(type + " • " + status);
            tvDetailCategory.setText(category != null ? category : "General");
            tvDetailLocation.setText(location != null ? location : "Campus");
            tvDetailDate.setText(date != null ? date : "Recent");
            tvDetailDescription.setText(description != null ? description : "No description provided.");

            if ("RESOLVED".equals(status) || "DELETED".equals(status)) {
                btnMarkResolved.setEnabled(false);
                btnMarkResolved.setText("Already Resolved / Closed");
            }
        }

        btnContactReporter.setOnClickListener(v -> Toast.makeText(this, "Contact request sent to reporter.", Toast.LENGTH_SHORT).show());

        btnMarkResolved.setOnClickListener(v -> {
            if (itemId != -1) {
                databaseHelper.updateItemStatus(itemId, "RESOLVED");
                Toast.makeText(this, "Item marked as resolved successfully in SQLite!", Toast.LENGTH_LONG).show();
                tvDetailTypeStatus.setText(type + " • RESOLVED");
                btnMarkResolved.setEnabled(false);
                btnMarkResolved.setText("Resolved");
            } else {
                Toast.makeText(this, "Error: Item ID not found.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
