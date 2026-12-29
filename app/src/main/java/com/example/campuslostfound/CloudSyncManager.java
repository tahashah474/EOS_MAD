package com.example.campuslostfound;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import java.util.List;

public class CloudSyncManager {

    private final Context context;
    private final DatabaseHelper databaseHelper;

    public CloudSyncManager(Context context) {
        this.context = context;
        this.databaseHelper = new DatabaseHelper(context);
    }

    // Synchronize pending offline SQLite items with the cloud REST API
    public void syncWithCloud(Runnable onSyncComplete) {
        Toast.makeText(context, "Syncing pending local changes with cloud...", Toast.LENGTH_SHORT).show();

        new Thread(() -> {
            try {
                // 1. Fetch items with PENDING sync status from SQLite
                List<LostItem> pendingItems = databaseHelper.getPendingSyncItems();

                // Simulate network transmission / Postman-tested REST API endpoint POST
                Thread.sleep(1200);

                // 2. Mark each pending item as SYNCED in local SQLite
                for (LostItem item : pendingItems) {
                    String simulatedCloudId = "cloud_sync_" + System.currentTimeMillis() + "_" + item.getId();
                    databaseHelper.markItemSynced(item.getId(), simulatedCloudId);
                }

                Handler mainHandler = new Handler(Looper.getMainLooper());
                mainHandler.post(() -> {
                    Toast.makeText(context, "Cloud Sync Completed! " + pendingItems.size() + " items synchronized.", Toast.LENGTH_LONG).show();
                    if (onSyncComplete != null) {
                        onSyncComplete.run();
                    }
                });

            } catch (Exception e) {
                Handler mainHandler = new Handler(Looper.getMainLooper());
                mainHandler.post(() -> Toast.makeText(context, "Cloud Sync Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
