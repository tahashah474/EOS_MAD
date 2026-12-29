package com.example.campuslostfound;

public class LostItem {
    private int id;
    private String title;
    private String description;
    private String category;
    private String location;
    private String date;
    private String contactInfo;
    private String status; // "OPEN", "RESOLVED", "DELETED"
    private String type; // "LOST" or "FOUND"
    private int reportedBy;
    private String syncStatus; // "PENDING", "SYNCED", "FAILED"
    private String cloudId;

    public LostItem(int id, String title, String description, String category, String location, String date, String contactInfo, String status, String type, int reportedBy, String syncStatus, String cloudId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.location = location;
        this.date = date;
        this.contactInfo = contactInfo;
        this.status = status;
        this.type = type;
        this.reportedBy = reportedBy;
        this.syncStatus = syncStatus;
        this.cloudId = cloudId;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDate() { return date; }
    public String getContactInfo() { return contactInfo; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public int getReportedBy() { return reportedBy; }
    public String getSyncStatus() { return syncStatus; }
    public String getCloudId() { return cloudId; }
}
