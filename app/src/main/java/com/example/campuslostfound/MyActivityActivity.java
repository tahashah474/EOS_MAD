package com.example.campuslostfound;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MyActivityActivity extends AppCompatActivity {

    ListView listViewMyItems;
    DatabaseHelper databaseHelper;
    List<LostItem> myItemList;
    LostItemAdapter adapter;
    int currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_activity);

        getWindow().setStatusBarColor(Color.rgb(23, 77, 54));
        getWindow().setNavigationBarColor(Color.rgb(255, 249, 233));

        databaseHelper = new DatabaseHelper(this);
        SharedPreferences prefs = getSharedPreferences("CampusPrefs", MODE_PRIVATE);
        currentUserId = prefs.getInt("user_id", 1);

        listViewMyItems = findViewById(R.id.listViewMyItems);
        loadMyItems();

        registerForContextMenu(listViewMyItems);

        listViewMyItems.setOnItemClickListener((parent, view, position, id) -> {
            LostItem item = myItemList.get(position);
            Intent intent = new Intent(MyActivityActivity.this, ItemDetailsActivity.class);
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

    private void loadMyItems() {
        myItemList = databaseHelper.getItemsByUser(currentUserId);
        adapter = new LostItemAdapter(this, myItemList);
        listViewMyItems.setAdapter(adapter);
    }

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
        LostItem selectedItem = myItemList.get(position);

        int id = item.getItemId();
        if (id == R.id.ctx_edit) {
            Toast.makeText(this, "Editing report: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_delete) {
            databaseHelper.deleteItem(selectedItem.getId());
            loadMyItems();
            Toast.makeText(this, "Deleted report: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_share) {
            Toast.makeText(this, "Sharing report: " + selectedItem.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
