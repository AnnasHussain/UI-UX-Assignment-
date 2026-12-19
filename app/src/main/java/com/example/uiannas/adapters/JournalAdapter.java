package com.example.uiannas.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.models.JournalEntryModel;
import java.util.List;

public class JournalAdapter extends RecyclerView.Adapter<JournalAdapter.JournalViewHolder> {

    private final List<JournalEntryModel> entryList;
    private final OnJournalActionListener listener;

    public interface OnJournalActionListener {
        void onDeleteClick(JournalEntryModel entry, int position);
    }

    public JournalAdapter(List<JournalEntryModel> entryList, OnJournalActionListener listener) {
        this.entryList = entryList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JournalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_journal, parent, false);
        return new JournalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JournalViewHolder holder, int position) {
        JournalEntryModel entry = entryList.get(position);
        holder.tvMealName.setText(entry.getMealName());
        holder.tvCategory.setText(entry.getCategory());
        holder.tvCalories.setText(entry.getCalories() + " kcal");
        holder.tvTimestamp.setText(entry.getTimestamp());

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(entry, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return entryList.size();
    }

    static class JournalViewHolder extends RecyclerView.ViewHolder {
        TextView tvMealName, tvCategory, tvCalories, tvTimestamp;
        ImageButton btnDelete;

        public JournalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMealName = itemView.findViewById(R.id.tvJournalMealName);
            tvCategory = itemView.findViewById(R.id.tvJournalCategory);
            tvCalories = itemView.findViewById(R.id.tvJournalCalories);
            tvTimestamp = itemView.findViewById(R.id.tvJournalTimestamp);
            btnDelete = itemView.findViewById(R.id.btnJournalDelete);
        }
    }
}
