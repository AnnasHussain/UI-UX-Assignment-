package com.example.uiannas.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.adapters.JournalAdapter;
import com.example.uiannas.models.JournalEntryModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FoodJournalFragment extends Fragment {

    private List<JournalEntryModel> entryList;
    private JournalAdapter adapter;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_food_journal, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewJournal);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        entryList = new ArrayList<>();
        // Seed initial mock entries
        entryList.add(new JournalEntryModel("1", "Oatmeal with Honey & Almonds", "Breakfast", 350, "8:30 AM"));
        entryList.add(new JournalEntryModel("2", "Whole Wheat Roti with Yellow Daal", "Lunch", 420, "1:15 PM"));
        entryList.add(new JournalEntryModel("3", "Chana Chaat Snack", "Snack", 220, "4:45 PM"));

        adapter = new JournalAdapter(entryList, (entry, position) -> {
            entryList.remove(position);
            adapter.notifyItemRemoved(position);
            Toast.makeText(requireContext(), "Meal entry deleted.", Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);

        FloatingActionButton fab = view.findViewById(R.id.fabAddMeal);
        fab.setOnClickListener(v -> showAddMealDialog());

        return view;
    }

    private void showAddMealDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_meal, null);
        TextInputEditText etName = dialogView.findViewById(R.id.etDialogMealName);
        TextInputEditText etCalories = dialogView.findViewById(R.id.etDialogCalories);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerDialogCategory);

        String[] categories = {"Breakfast", "Lunch", "Dinner", "Snack"};
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(catAdapter);

        new MaterialAlertDialogBuilder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Add", (dialog, which) -> {
                String name = etName.getText() != null ? etName.getText().toString().trim() : "Custom Meal";
                if (name.isEmpty()) name = "Custom Meal";
                String calStr = etCalories.getText() != null ? etCalories.getText().toString().trim() : "300";
                int cals = 300;
                try {
                    cals = Integer.parseInt(calStr);
                } catch (NumberFormatException ignored) {}
                String category = spinnerCategory.getSelectedItem().toString();
                String time = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());

                JournalEntryModel newEntry = new JournalEntryModel(String.valueOf(System.currentTimeMillis()), name, category, cals, time);
                entryList.add(0, newEntry);
                adapter.notifyItemInserted(0);
                recyclerView.scrollToPosition(0);
                Toast.makeText(requireContext(), "Meal added to journal!", Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}
