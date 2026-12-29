package com.example.campuslostfound;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ImageButton btnOpenDrawer;
    TextView tvWelcomeUser, tvStatOpen, tvStatLost, tvStatFound;
    CardView cardLostItems, cardFoundItems, cardReportItem, cardMyReports;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        btnOpenDrawer = findViewById(R.id.btnOpenDrawer);
        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        tvStatOpen = findViewById(R.id.tvStatOpen);
        tvStatLost = findViewById(R.id.tvStatLost);
        tvStatFound = findViewById(R.id.tvStatFound);

        cardLostItems = findViewById(R.id.cardLostItems);
        cardFoundItems = findViewById(R.id.cardFoundItems);
        cardReportItem = findViewById(R.id.cardReportItem);
        cardMyReports = findViewById(R.id.cardMyReports);

        SharedPreferences prefs = getSharedPreferences("CampusPrefs", MODE_PRIVATE);
        String userName = prefs.getString("user_name", "Student");
        tvWelcomeUser.setText("Welcome back, " + userName);

        // Load Live Statistics from SQLite
        int openCount = databaseHelper.getOpenReportsCount();
        int lostCount = databaseHelper.getLostItemsCount();
        int foundCount = databaseHelper.getFoundItemsCount();

        tvStatOpen.setText(String.valueOf(openCount));
        tvStatLost.setText(String.valueOf(lostCount));
        tvStatFound.setText(String.valueOf(foundCount));

        btnOpenDrawer.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_all_items) {
                startActivity(new Intent(DashboardActivity.this, LostItemsActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_tabs) {
                startActivity(new Intent(DashboardActivity.this, TabbedItemsActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_webview) {
                startActivity(new Intent(DashboardActivity.this, WebViewActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_settings) {
                Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_logout) {
                prefs.edit().clear().apply();
                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
            return true;
        });

        cardLostItems.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, LostItemsActivity.class));
        });

        cardFoundItems.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, TabbedItemsActivity.class));
        });

        cardReportItem.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, ReportItemActivity.class));
        });

        cardMyReports.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, MyActivityActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh statistics when returning to dashboard
        if (databaseHelper != null && tvStatOpen != null) {
            tvStatOpen.setText(String.valueOf(databaseHelper.getOpenReportsCount()));
            tvStatLost.setText(String.valueOf(databaseHelper.getLostItemsCount()));
            tvStatFound.setText(String.valueOf(databaseHelper.getFoundItemsCount()));
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            startActivity(new Intent(DashboardActivity.this, LostItemsActivity.class));
            return true;
        } else if (id == R.id.action_cloud_sync) {
            new CloudSyncManager(this).syncWithCloud(() -> {
                if (databaseHelper != null) {
                    tvStatOpen.setText(String.valueOf(databaseHelper.getOpenReportsCount()));
                    tvStatLost.setText(String.valueOf(databaseHelper.getLostItemsCount()));
                    tvStatFound.setText(String.valueOf(databaseHelper.getFoundItemsCount()));
                }
            });
            return true;
        } else if (id == R.id.action_refresh) {
            if (databaseHelper != null) {
                tvStatOpen.setText(String.valueOf(databaseHelper.getOpenReportsCount()));
                tvStatLost.setText(String.valueOf(databaseHelper.getLostItemsCount()));
                tvStatFound.setText(String.valueOf(databaseHelper.getFoundItemsCount()));
            }
            Toast.makeText(this, "Dashboard data refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "Campus Lost & Found - PMAS Arid Agriculture University", Toast.LENGTH_LONG).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
