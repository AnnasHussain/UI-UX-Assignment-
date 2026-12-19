package com.example.uiannas.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.models.MealModel;
import java.util.List;

public class MealAdapter extends RecyclerView.Adapter<MealAdapter.MealViewHolder> {

    private final List<MealModel> mealList;
    private final OnMealActionListener listener;

    public interface OnMealActionListener {
        void onLikeClick(MealModel meal, int position);
        void onDismissClick(MealModel meal, int position);
    }

    public MealAdapter(List<MealModel> mealList, OnMealActionListener listener) {
        this.mealList = mealList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_meal, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        MealModel meal = mealList.get(position);
        holder.tvTitle.setText(meal.getTitle());
        holder.tvCategory.setText(meal.getCategory());
        holder.tvDescription.setText(meal.getDescription());
        holder.tvNutrition.setText(meal.getCalories() + " kcal • P: " + meal.getProtein() + "g • C: " + meal.getCarbs() + "g • F: " + meal.getFat() + "g");
        holder.tvPrepTime.setText("⏱ " + meal.getPrepTime());
        holder.tvIngredients.setText("Ingredients: " + meal.getIngredients());
        holder.tvReason.setText("🤖 " + meal.getReason());

        holder.btnLike.setText(meal.isLiked() ? "♥ Liked" : "♡ Like");
        holder.btnLike.setOnClickListener(v -> {
            meal.setLiked(!meal.isLiked());
            notifyItemChanged(position);
            if (listener != null) {
                listener.onLikeClick(meal, position);
            }
        });

        holder.btnDismiss.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDismissClick(meal, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mealList.size();
    }

    static class MealViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvDescription, tvNutrition, tvPrepTime, tvIngredients, tvReason;
        Button btnLike, btnDismiss;

        public MealViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvMealTitle);
            tvCategory = itemView.findViewById(R.id.tvMealCategory);
            tvDescription = itemView.findViewById(R.id.tvMealDescription);
            tvNutrition = itemView.findViewById(R.id.tvMealNutrition);
            tvPrepTime = itemView.findViewById(R.id.tvMealPrepTime);
            tvIngredients = itemView.findViewById(R.id.tvMealIngredients);
            tvReason = itemView.findViewById(R.id.tvMealReason);
            btnLike = itemView.findViewById(R.id.btnMealLike);
            btnDismiss = itemView.findViewById(R.id.btnMealDismiss);
        }
    }
}
