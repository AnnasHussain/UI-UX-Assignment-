package com.example.uiannas.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.models.ChatMessageModel;
import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_USER = 1;
    private static final int VIEW_TYPE_AI = 2;

    private final List<ChatMessageModel> chatList;

    public ChatAdapter(List<ChatMessageModel> chatList) {
        this.chatList = chatList;
    }

    @Override
    public int getItemViewType(int position) {
        return chatList.get(position).isUser() ? VIEW_TYPE_USER : VIEW_TYPE_AI;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_USER) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_user, parent, false);
            return new UserChatViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_ai, parent, false);
            return new AiChatViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessageModel msg = chatList.get(position);
        if (holder instanceof UserChatViewHolder) {
            ((UserChatViewHolder) holder).tvMessage.setText(msg.getMessage());
            ((UserChatViewHolder) holder).tvTimestamp.setText(msg.getTimestamp());
        } else if (holder instanceof AiChatViewHolder) {
            ((AiChatViewHolder) holder).tvMessage.setText(msg.getMessage());
            ((AiChatViewHolder) holder).tvTimestamp.setText(msg.getTimestamp());
        }
    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }

    static class UserChatViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessage, tvTimestamp;

        public UserChatViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMessage = itemView.findViewById(R.id.tvUserMessage);
            tvTimestamp = itemView.findViewById(R.id.tvUserTimestamp);
        }
    }

    static class AiChatViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessage, tvTimestamp;

        public AiChatViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMessage = itemView.findViewById(R.id.tvAiMessage);
            tvTimestamp = itemView.findViewById(R.id.tvAiTimestamp);
        }
    }
}
