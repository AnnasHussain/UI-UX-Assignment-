package com.example.uiannas.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.uiannas.MainActivity;
import com.example.uiannas.R;
import com.example.uiannas.utils.AiRecommendationEngine;
import com.example.uiannas.utils.PreferenceManager;

public class DashboardFragment extends Fragment {

    private PreferenceManager preferenceManager;
    private TextView tvWaterCount;
    private int currentWater = 5;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        preferenceManager = new PreferenceManager(requireContext());
        currentWater = preferenceManager.getWaterIntake();

        TextView tvGreeting = view.findViewById(R.id.tvDashboardGreeting);
        TextView tvGoal = view.findViewById(R.id.tvDashboardGoal);
        TextView tvTip = view.findViewById(R.id.tvDailyTip);
        tvWaterCount = view.findViewById(R.id.tvWaterCount);
        Button btnAddWater = view.findViewById(R.id.btnAddWater);
        Button btnSuggestions = view.findViewById(R.id.btnDashboardGetSuggestions);

        tvGreeting.setText("Hello, " + preferenceManager.getUserName() + "!");
        tvGoal.setText("Goal: " + preferenceManager.getWellnessGoal());
        tvTip.setText(AiRecommendationEngine.getDailyTip());
        updateWaterText();

        btnAddWater.setOnClickListener(v -> {
            currentWater++;
            preferenceManager.setWaterIntake(currentWater);
            updateWaterText();
            Toast.makeText(requireContext(), "Water intake updated!", Toast.LENGTH_SHORT).show();
        });

        btnSuggestions.setOnClickListener(v -> {
            // Navigate to recommendations fragment via MainActivity
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToRecommendations();
            }
        });

        return view;
    }

    private void updateWaterText() {
        if (tvWaterCount != null) {
            tvWaterCount.setText(currentWater + " / 8 glasses today");
        }
    }
}
