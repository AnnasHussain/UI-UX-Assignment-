package com.example.uiannas.models;

public class MealModel {
    private String id;
    private String title;
    private String category; // Breakfast, Lunch, Dinner, Snack
    private String description;
    private int calories;
    private int protein;
    private int carbs;
    private int fat;
    private String prepTime;
    private String ingredients;
    private String reason;
    private boolean isLiked;

    public MealModel(String id, String title, String category, String description, int calories, int protein, int carbs, int fat, String prepTime, String ingredients, String reason) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.prepTime = prepTime;
        this.ingredients = ingredients;
        this.reason = reason;
        this.isLiked = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public int getCalories() { return calories; }
    public int getProtein() { return protein; }
    public int getCarbs() { return carbs; }
    public int getFat() { return fat; }
    public String getPrepTime() { return prepTime; }
    public String getIngredients() { return ingredients; }
    public String getReason() { return reason; }
    public boolean isLiked() { return isLiked; }
    public void setLiked(boolean liked) { isLiked = liked; }
}
