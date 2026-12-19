package com.example.uiannas.models;

public class JournalEntryModel {
    private String id;
    private String mealName;
    private String category;
    private int calories;
    private String timestamp;

    public JournalEntryModel(String id, String mealName, String category, int calories, String timestamp) {
        this.id = id;
        this.mealName = mealName;
        this.category = category;
        this.calories = calories;
        this.timestamp = timestamp;
    }

    public String getId() { return id; }
    public String getMealName() { return mealName; }
    public String getCategory() { return category; }
    public int getCalories() { return calories; }
    public String getTimestamp() { return timestamp; }
}
