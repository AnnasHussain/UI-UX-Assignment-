package com.example.uiannas.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static final String PREF_NAME = "NutriSensePrefs";
    private static final String KEY_IS_SETUP_COMPLETE = "is_setup_complete";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_DIETARY_PREF = "dietary_pref";
    private static final String KEY_FOOD_CATEGORIES = "food_categories";
    private static final String KEY_ACTIVITY_LEVEL = "activity_level";
    private static final String KEY_MEAL_TIMING = "meal_timing";
    private static final String KEY_WELLNESS_GOAL = "wellness_goal";
    private static final String KEY_DISLIKES = "dislikes";
    private static final String KEY_WATER_INTAKE = "water_intake";
    private static final String KEY_DARK_MODE = "dark_mode";

    private final SharedPreferences prefs;

    public PreferenceManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isSetupComplete() {
        return prefs.getBoolean(KEY_IS_SETUP_COMPLETE, false);
    }

    public void setSetupComplete(boolean complete) {
        prefs.edit().putBoolean(KEY_IS_SETUP_COMPLETE, complete).apply();
    }

    public void saveUserProfile(String name, String dietaryPref, String foodCategories, String activityLevel, String mealTiming, String wellnessGoal, String dislikes) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_USER_NAME, name);
        editor.putString(KEY_DIETARY_PREF, dietaryPref);
        editor.putString(KEY_FOOD_CATEGORIES, foodCategories);
        editor.putString(KEY_ACTIVITY_LEVEL, activityLevel);
        editor.putString(KEY_MEAL_TIMING, mealTiming);
        editor.putString(KEY_WELLNESS_GOAL, wellnessGoal);
        editor.putString(KEY_DISLIKES, dislikes);
        editor.putBoolean(KEY_IS_SETUP_COMPLETE, true);
        editor.apply();
    }

    public String getUserName() {
        return prefs.getString(KEY_USER_NAME, "Valued User");
    }

    public String getDietaryPref() {
        return prefs.getString(KEY_DIETARY_PREF, "Balanced");
    }

    public String getWellnessGoal() {
        return prefs.getString(KEY_WELLNESS_GOAL, "Maintain Healthy Weight");
    }

    public String getDislikes() {
        return prefs.getString(KEY_DISLIKES, "None");
    }

    public int getWaterIntake() {
        return prefs.getInt(KEY_WATER_INTAKE, 5); // default 5 glasses
    }

    public void setWaterIntake(int glasses) {
        prefs.edit().putInt(KEY_WATER_INTAKE, glasses).apply();
    }

    public boolean isDarkMode() {
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }

    public void setDarkMode(boolean darkMode) {
        prefs.edit().putBoolean(KEY_DARK_MODE, darkMode).apply();
    }

    public void clearAll() {
        prefs.edit().clear().apply();
    }
}
