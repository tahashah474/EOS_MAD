package com.example.campuslostfound;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class LostItemsActivity extends AppCompatActivity {

    ListView listViewItems;
    DatabaseHelper databaseHelper;
    List<LostItem> itemList;
    LostItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lost_items);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);
        listViewItems = findViewById(R.id.listViewItems);

        loadItems();

        // Register for Context Menu
        registerForContextMenu(listViewItems);

        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            LostItem item = itemList.get(position);
            Intent intent = new Intent(LostItemsActivity.this, ItemDetailsActivity.class);
            intent.putExtra("item_id", item.getId());
            intent.putExtra("title", item.getTitle());
            intent.putExtra("category", item.getCategory());
            intent.putExtra("location", item.getLocation());
            intent.putExtra("date", item.getDate());
            intent.putExtra("description", item.getDescription());
            intent.putExtra("type", item.getType());
            intent.putExtra("status", item.getStatus());
            startActivity(intent);
        });
    }

    private void loadItems() {
        itemList = databaseHelper.getAllItems();
        adapter = new LostItemAdapter(this, itemList);
        listViewItems.setAdapter(adapter);
    }

    // Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            Toast.makeText(this, "Search action clicked", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_cloud_sync) {
            new CloudSyncManager(this).syncWithCloud(this::loadItems);
            return true;
        } else if (id == R.id.action_refresh) {
            loadItems();
            Toast.makeText(this, "Items refreshed from database", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings opened", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "Campus Lost & Found v1.0 - Assignment 3", Toast.LENGTH_LONG).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return super.onContextItemSelected(item);

        int position = info.position;
        LostItem selectedItem = itemList.get(position);

        int id = item.getItemId();
        if (id == R.id.ctx_edit) {
            Toast.makeText(this, "Editing: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_delete) {
            databaseHelper.deleteItem(selectedItem.getId());
            loadItems();
            Toast.makeText(this, "Deleted: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_share) {
            Toast.makeText(this, "Sharing: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
