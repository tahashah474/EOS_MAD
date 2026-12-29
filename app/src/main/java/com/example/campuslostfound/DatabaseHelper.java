package com.example.campuslostfound;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "campus_lost_found.db";
    private static final int DATABASE_VERSION = 3;

    // Users table
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "id";
    public static final String COLUMN_FULL_NAME = "full_name";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PASSWORD = "password";

    // Items table
    public static final String TABLE_ITEMS = "items";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_CONTACT_INFO = "contact_info";
    public static final String COLUMN_STATUS = "status"; // "OPEN", "RESOLVED", "DELETED"
    public static final String COLUMN_TYPE = "type"; // "LOST" or "FOUND"
    public static final String COLUMN_REPORTED_BY = "reported_by"; // user id
    public static final String COLUMN_SYNC_STATUS = "sync_status"; // "PENDING", "SYNCED", "FAILED"
    public static final String COLUMN_CLOUD_ID = "cloud_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_FULL_NAME + " TEXT, "
                + COLUMN_EMAIL + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT)";
        db.execSQL(CREATE_USERS_TABLE);

        String CREATE_ITEMS_TABLE = "CREATE TABLE " + TABLE_ITEMS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITLE + " TEXT, "
                + COLUMN_DESCRIPTION + " TEXT, "
                + COLUMN_CATEGORY + " TEXT, "
                + COLUMN_LOCATION + " TEXT, "
                + COLUMN_DATE + " TEXT, "
                + COLUMN_CONTACT_INFO + " TEXT, "
                + COLUMN_STATUS + " TEXT, "
                + COLUMN_TYPE + " TEXT, "
                + COLUMN_REPORTED_BY + " INTEGER, "
                + COLUMN_SYNC_STATUS + " TEXT, "
                + COLUMN_CLOUD_ID + " TEXT)";
        db.execSQL(CREATE_ITEMS_TABLE);

        // Insert a default test user
        registerUserInternal(db, "Student Demo", "student@campus.edu", "password123");

        // Insert sample items
        insertSampleData(db, 1);
    }

    private void registerUserInternal(SQLiteDatabase db, String fullName, String email, String password) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_FULL_NAME, fullName);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        db.insert(TABLE_USERS, null, values);
    }

    private void insertSampleData(SQLiteDatabase db, int userId) {
        addItemInternal(db, "Student ID Card", "Lost near Computer Science department", "Cards & IDs", "Block A, Room 102", "2025-05-10", "student@campus.edu", "OPEN", "LOST", userId, "SYNCED", "cloud_1");
        addItemInternal(db, "MacBook Pro Charger", "Left in Library 2nd floor study desk", "Electronics", "Central Library", "2025-05-12", "student@campus.edu", "OPEN", "LOST", userId, "SYNCED", "cloud_2");
        addItemInternal(db, "Scientific Calculator", "Casio fx-991ES Plus found in Science Hall", "Electronics", "Hall 3", "2025-05-13", "student@campus.edu", "OPEN", "FOUND", userId, "SYNCED", "cloud_3");
        addItemInternal(db, "Blue Water Bottle", "Milton insulated bottle found in Cafeteria", "Accessories", "Student Cafeteria", "2025-05-14", "student@campus.edu", "OPEN", "FOUND", userId, "SYNCED", "cloud_4");
        addItemInternal(db, "Campus Hostel Key", "Hostel room key ring with red strap", "Keys", "Hostel Block B", "2025-05-14", "student@campus.edu", "OPEN", "LOST", userId, "SYNCED", "cloud_5");
    }

    private void addItemInternal(SQLiteDatabase db, String title, String desc, String category, String loc, String date, String contact, String status, String type, int reportedBy, String syncStatus, String cloudId) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_DESCRIPTION, desc);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_LOCATION, loc);
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_CONTACT_INFO, contact);
        values.put(COLUMN_STATUS, status);
        values.put(COLUMN_TYPE, type);
        values.put(COLUMN_REPORTED_BY, reportedBy);
        values.put(COLUMN_SYNC_STATUS, syncStatus);
        values.put(COLUMN_CLOUD_ID, cloudId);
        db.insert(TABLE_ITEMS, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // User Authentication Methods
    public boolean registerUser(String fullName, String email, String password) {
        if (checkEmailExists(email)) {
            return false;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FULL_NAME, fullName);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        long id = db.insert(TABLE_USERS, null, values);
        db.close();
        return id != -1;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COLUMN_USER_ID}, COLUMN_EMAIL + "=?", new String[]{email}, null, null, null);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public User authenticateUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COLUMN_EMAIL + "=? AND " + COLUMN_PASSWORD + "=?", new String[]{email, password}, null, null, null);
        User user = null;
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID));
            String fullName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FULL_NAME));
            String userEmail = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
            user = new User(id, fullName, userEmail);
        }
        cursor.close();
        db.close();
        return user;
    }

    public boolean updatePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PASSWORD, newPassword);
        int rows = db.update(TABLE_USERS, values, COLUMN_EMAIL + "=?", new String[]{email});
        db.close();
        return rows > 0;
    }

    // Item Management Methods
    public long insertItem(String title, String description, String category, String location, String date, String contactInfo, String status, String type, int reportedBy) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_DESCRIPTION, description);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_LOCATION, location);
        values.put(COLUMN_DATE, date);
        values.put(COLUMN_CONTACT_INFO, contactInfo);
        values.put(COLUMN_STATUS, status);
        values.put(COLUMN_TYPE, type);
        values.put(COLUMN_REPORTED_BY, reportedBy);
        values.put(COLUMN_SYNC_STATUS, "PENDING"); // Mark as pending for cloud sync
        values.put(COLUMN_CLOUD_ID, "");
        long id = db.insert(TABLE_ITEMS, null, values);
        db.close();
        return id;
    }

    public List<LostItem> getAllItems() {
        List<LostItem> itemList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ITEMS + " WHERE " + COLUMN_STATUS + " != 'DELETED' ORDER BY " + COLUMN_ID + " DESC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String loc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_INFO));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
                int reportedBy = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REPORTED_BY));
                String syncStatus = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));
                String cloudId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOUD_ID));

                itemList.add(new LostItem(id, title, desc, category, loc, date, contact, status, type, reportedBy, syncStatus, cloudId));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return itemList;
    }

    public List<LostItem> getItemsByType(String itemType) {
        List<LostItem> itemList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ITEMS, null, COLUMN_TYPE + "=? AND " + COLUMN_STATUS + " != 'DELETED'", new String[]{itemType}, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String loc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_INFO));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
                int reportedBy = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REPORTED_BY));
                String syncStatus = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));
                String cloudId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOUD_ID));

                itemList.add(new LostItem(id, title, desc, category, loc, date, contact, status, type, reportedBy, syncStatus, cloudId));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return itemList;
    }

    public List<LostItem> getItemsByUser(int userId) {
        List<LostItem> itemList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ITEMS, null, COLUMN_REPORTED_BY + "=? AND " + COLUMN_STATUS + " != 'DELETED'", new String[]{String.valueOf(userId)}, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String loc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_INFO));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
                int reportedBy = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REPORTED_BY));
                String syncStatus = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));
                String cloudId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOUD_ID));

                itemList.add(new LostItem(id, title, desc, category, loc, date, contact, status, type, reportedBy, syncStatus, cloudId));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return itemList;
    }

    public void updateItemStatus(int id, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_STATUS, newStatus);
        values.put(COLUMN_SYNC_STATUS, "PENDING"); // Mark pending for sync when status changes
        db.update(TABLE_ITEMS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public void deleteItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        // Implement tombstone marker (status = 'DELETED') so deletion synchronizes with cloud
        ContentValues values = new ContentValues();
        values.put(COLUMN_STATUS, "DELETED");
        values.put(COLUMN_SYNC_STATUS, "PENDING");
        db.update(TABLE_ITEMS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<LostItem> getPendingSyncItems() {
        List<LostItem> itemList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ITEMS, null, COLUMN_SYNC_STATUS + "=?", new String[]{"PENDING"}, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String loc = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATE));
                String contact = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTACT_INFO));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS));
                String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
                int reportedBy = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_REPORTED_BY));
                String syncStatus = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));
                String cloudId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOUD_ID));

                itemList.add(new LostItem(id, title, desc, category, loc, date, contact, status, type, reportedBy, syncStatus, cloudId));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return itemList;
    }

    public void markItemSynced(int id, String cloudId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SYNC_STATUS, "SYNCED");
        if (cloudId != null && !cloudId.isEmpty()) {
            values.put(COLUMN_CLOUD_ID, cloudId);
        }
        db.update(TABLE_ITEMS, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public int getOpenReportsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ITEMS + " WHERE " + COLUMN_STATUS + "='OPEN'", null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return count;
    }

    public int getLostItemsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ITEMS + " WHERE " + COLUMN_TYPE + "='LOST' AND " + COLUMN_STATUS + "='OPEN'", null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return count;
    }

    public int getFoundItemsCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_ITEMS + " WHERE " + COLUMN_TYPE + "='FOUND' AND " + COLUMN_STATUS + "='OPEN'", null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return count;
    }
}
