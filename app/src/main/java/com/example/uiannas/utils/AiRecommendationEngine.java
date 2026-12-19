package com.example.uiannas.utils;

import com.example.uiannas.models.MealModel;
import java.util.ArrayList;
import java.util.List;

public class AiRecommendationEngine {

    public static List<MealModel> getRecommendedMeals() {
        List<MealModel> list = new ArrayList<>();
        list.add(new MealModel(
            "1",
            "Whole Wheat Roti with Yellow Daal",
            "Lunch",
            "Traditional Pakistani comforting yellow moong daal served with freshly made whole wheat flatbread (roti) and side salad.",
            420, 18, 65, 10,
            "20 mins",
            "Whole wheat flour, split yellow moong lentils, turmeric, garlic, ginger, ghee, fresh tomatoes, coriander.",
            "Recommended because it matches your preference for balanced traditional Pakistani home-cooked meals with high plant-based protein."
        ));

        list.add(new MealModel(
            "2",
            "Grilled Chicken Breast with Brown Rice",
            "Dinner",
            "Tender grilled chicken breast seasoned with mild spices, served alongside steamed brown rice and sautéed vegetables.",
            480, 42, 45, 12,
            "25 mins",
            "Chicken breast, brown rice, bell peppers, carrots, olive oil, black pepper, lemon juice.",
            "Tailored for your goal of lean muscle maintenance and clean macronutrient balance."
        ));

        list.add(new MealModel(
            "3",
            "Oatmeal with Honey, Almonds & Banana",
            "Breakfast",
            "Warm rolled oats cooked in low-fat milk, topped with sliced banana, crunchy almonds, and a drizzle of organic honey.",
            350, 12, 58, 8,
            "10 mins",
            "Rolled oats, skimmed milk, banana, almonds, honey, cinnamon.",
            "Provides sustained morning energy and essential fiber to start your active day."
        ));

        list.add(new MealModel(
            "4",
            "Chana Chaat Salad (Spiced Chickpea Snack)",
            "Snack",
            "Protein-packed boiled chickpeas tossed with diced tomatoes, onions, fresh coriander, lemon juice, and tangy chaat masala.",
            220, 10, 32, 5,
            "10 mins",
            "Boiled chickpeas, onions, tomatoes, green chilies, lemon juice, chaat masala, fresh coriander.",
            "A light, nutrient-dense traditional snack to curb afternoon cravings without heavy calories."
        ));

        list.add(new MealModel(
            "5",
            "Chicken Karahi (Light Home Style) with Roti",
            "Dinner",
            "Aromatic chicken karahi cooked in fresh tomato gravy with ginger and green chilies, served with a warm whole wheat roti.",
            510, 38, 48, 16,
            "30 mins",
            "Chicken pieces, fresh tomatoes, ginger juliennes, green chilies, cumin, coriander powder, whole wheat roti.",
            "Suggested based on your liking for rich culinary flavors prepared with healthy cooking oils."
        ));

        return list;
    }

    public static String getDailyTip() {
        return "💡 Wellness Tip: Drink a full glass of water 30 minutes before your meals to aid digestion and support mindful eating.";
    }

    public static String getAssistantResponse(String query) {
        String q = query.toLowerCase();
        if (q.contains("breakfast") || q.contains("morning")) {
            return "For breakfast, I recommend warm oatmeal with honey and almonds or a boiled egg with whole wheat toast. Both provide sustained energy and balanced macronutrients!";
        } else if (q.contains("rice") || q.contains("vegetable") || q.contains("veggies")) {
            return "With rice and vegetables, you can prepare a delicious vegetable Pulao or stir-fry brown rice with bell peppers, carrots, and peas with a dash of soy sauce and black pepper.";
        } else if (q.contains("protein") || q.contains("muscle")) {
            return "To boost protein intake, try grilled chicken breast, yellow daal (lentils), chickpeas (Chana Chaat), or Greek yogurt. These are wholesome and fit your wellness goals.";
        } else if (q.contains("lunch") || q.contains("balanced")) {
            return "A balanced lunch idea is Whole Wheat Roti with Yellow Daal and a fresh cucumber-tomato salad. It offers complex carbs, fiber, and plant protein.";
        } else {
            return "That's a great question! As your NutriSense AI companion, I recommend focusing on whole foods, staying hydrated, and balancing your carbs, proteins, and healthy fats. Always check individual ingredient labels for allergens!";
        }
    }
}
