package com.example.uiannas.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import com.example.uiannas.R;
import com.example.uiannas.WelcomeActivity;
import com.example.uiannas.utils.PreferenceManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsFragment extends Fragment {

    private PreferenceManager preferenceManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        preferenceManager = new PreferenceManager(requireContext());

        TextView tvName = view.findViewById(R.id.tvSettingsName);
        TextView tvDiet = view.findViewById(R.id.tvSettingsDiet);
        TextView tvGoal = view.findViewById(R.id.tvSettingsGoal);
        SwitchMaterial switchDarkMode = view.findViewById(R.id.switchDarkMode);
        MaterialButton btnReset = view.findViewById(R.id.btnResetPreferences);

        tvName.setText("Name: " + preferenceManager.getUserName());
        tvDiet.setText("Dietary Preference: " + preferenceManager.getDietaryPref());
        tvGoal.setText("Goal: " + preferenceManager.getWellnessGoal());

        switchDarkMode.setChecked(preferenceManager.isDarkMode());
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            preferenceManager.setDarkMode(isChecked);
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        btnReset.setOnClickListener(v -> {
            preferenceManager.clearAll();
            Toast.makeText(requireContext(), "Preferences reset.", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(requireContext(), WelcomeActivity.class));
            requireActivity().finish();
        });

        return view;
    }
}
