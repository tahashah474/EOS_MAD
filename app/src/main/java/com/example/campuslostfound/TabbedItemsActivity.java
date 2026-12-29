package com.example.campuslostfound;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

import java.util.List;

public class TabbedItemsActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ListView listViewTabItems;
    DatabaseHelper databaseHelper;
    LostItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabbed_items);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);
        tabLayout = findViewById(R.id.tabLayout);
        listViewTabItems = findViewById(R.id.listViewTabItems);

        // Add Tabs
        tabLayout.addTab(tabLayout.newTab().setText("All Items"));
        tabLayout.addTab(tabLayout.newTab().setText("Lost Items"));
        tabLayout.addTab(tabLayout.newTab().setText("Found Items"));

        // Load default (All Items)
        loadItemsByType("All");

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) {
                    loadItemsByType("All");
                } else if (position == 1) {
                    loadItemsByType("Lost");
                } else if (position == 2) {
                    loadItemsByType("Found");
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void loadItemsByType(String type) {
        List<LostItem> list;
        if (type.equals("All")) {
            list = databaseHelper.getAllItems();
        } else {
            list = databaseHelper.getItemsByType(type);
        }
        adapter = new LostItemAdapter(this, list);
        listViewTabItems.setAdapter(adapter);
    }
}
