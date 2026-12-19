package com.example.uiannas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.uiannas.utils.PreferenceManager;
import com.google.android.material.textfield.TextInputEditText;

public class PersonalizationActivity extends AppCompatActivity {

    private TextInputEditText etName, etCategories, etDislikes;
    private Spinner spinnerDietary, spinnerActivity, spinnerGoal;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personalization);

        preferenceManager = new PreferenceManager(this);

        etName = findViewById(R.id.etName);
        etCategories = findViewById(R.id.etCategories);
        etDislikes = findViewById(R.id.etDislikes);
        spinnerDietary = findViewById(R.id.spinnerDietary);
        spinnerActivity = findViewById(R.id.spinnerActivity);
        spinnerGoal = findViewById(R.id.spinnerGoal);
        Button btnSave = findViewById(R.id.btnSavePreferences);

        setupSpinners();

        btnSave.setOnClickListener(v -> {
            String name = etName.getText() != null ? etName.getText().toString().trim() : "";
            if (name.isEmpty()) {
                name = "NutriSense User";
            }
            String categories = etCategories.getText() != null ? etCategories.getText().toString().trim() : "Pakistani, Healthy Bowls";
            String dislikes = etDislikes.getText() != null ? etDislikes.getText().toString().trim() : "None";
            String dietary = spinnerDietary.getSelectedItem().toString();
            String activity = spinnerActivity.getSelectedItem().toString();
            String goal = spinnerGoal.getSelectedItem().toString();

            preferenceManager.saveUserProfile(name, dietary, categories, activity, "Regular", goal, dislikes);
            Toast.makeText(this, "Preferences saved successfully!", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(PersonalizationActivity.this, MainActivity.class));
            finish();
        });
    }

    private void setupSpinners() {
        String[] diets = {"Balanced", "High Protein", "Vegetarian", "Keto", "Low Carb", "Pakistani Traditional"};
        ArrayAdapter<String> dietAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, diets);
        spinnerDietary.setAdapter(dietAdapter);

        String[] activities = {"Sedentary", "Lightly Active", "Moderately Active", "Very Active"};
        ArrayAdapter<String> activityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, activities);
        spinnerActivity.setAdapter(activityAdapter);

        String[] goals = {"Maintain Healthy Weight", "Fat Loss / Weight Loss", "Muscle Gain", "Improve General Wellness"};
        ArrayAdapter<String> goalAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, goals);
        spinnerGoal.setAdapter(goalAdapter);
    }
}
