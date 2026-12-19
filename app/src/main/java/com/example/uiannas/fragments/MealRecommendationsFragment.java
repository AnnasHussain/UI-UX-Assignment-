package com.example.uiannas.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.adapters.MealAdapter;
import com.example.uiannas.models.MealModel;
import com.example.uiannas.utils.AiRecommendationEngine;
import java.util.List;

public class MealRecommendationsFragment extends Fragment {

    private List<MealModel> mealList;
    private MealAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_meal_recommendations, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewMeals);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        mealList = AiRecommendationEngine.getRecommendedMeals();

        adapter = new MealAdapter(mealList, new MealAdapter.OnMealActionListener() {
            @Override
            public void onLikeClick(MealModel meal, int position) {
                String msg = meal.isLiked() ? "Liked! Preference saved." : "Unliked.";
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDismissClick(MealModel meal, int position) {
                mealList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(requireContext(), "Meal dismissed. Future recommendations will adapt.", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);

        return view;
    }
}
