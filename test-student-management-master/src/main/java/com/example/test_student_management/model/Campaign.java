package com.example.test_student_management.model;

public class Campaign {
    private int id;
    private String title;
    private String setting;
    private String description;

    public Campaign() {}

    public Campaign(int id, String title, String setting, String description) {
        this.id = id;
        this.title = title;
        this.setting = setting;
        this.description = description;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSetting() { return setting; }
    public void setSetting(String setting) { this.setting = setting; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() { return title + " (" + setting + ")"; }
}