package com.example.uiannas.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.uiannas.R;
import com.example.uiannas.adapters.ChatAdapter;
import com.example.uiannas.models.ChatMessageModel;
import com.example.uiannas.utils.AiRecommendationEngine;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AiAssistantFragment extends Fragment {

    private List<ChatMessageModel> chatList;
    private ChatAdapter adapter;
    private RecyclerView recyclerView;
    private TextInputEditText etInput;
    private ActivityResultLauncher<Intent> speechLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        speechLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    ArrayList<String> matches = result.getData().getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                    if (matches != null && !matches.isEmpty()) {
                        String spokenText = matches.get(0);
                        etInput.setText(spokenText);
                        sendMessage(spokenText);
                    }
                }
            }
        );
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ai_assistant, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewChat);
        etInput = view.findViewById(R.id.etChatInput);
        FloatingActionButton btnSend = view.findViewById(R.id.btnSendChat);
        ImageButton btnVoice = view.findViewById(R.id.btnVoiceInput);

        Button btnPrompt1 = view.findViewById(R.id.btnPrompt1);
        Button btnPrompt2 = view.findViewById(R.id.btnPrompt2);
        Button btnPrompt3 = view.findViewById(R.id.btnPrompt3);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        chatList = new ArrayList<>();

        // Initial welcome message from AI
        chatList.add(new ChatMessageModel(
            "Hello! I am your NutriSense AI Nutrition Assistant. Ask me anything about meal planning, recipes, or healthy eating!",
            false,
            getCurrentTime()
        ));

        adapter = new ChatAdapter(chatList);
        recyclerView.setAdapter(adapter);

        btnSend.setOnClickListener(v -> {
            String text = etInput.getText() != null ? etInput.getText().toString().trim() : "";
            if (!text.isEmpty()) {
                sendMessage(text);
                etInput.setText("");
            }
        });

        btnVoice.setOnClickListener(v -> startVoiceRecognition());

        btnPrompt1.setOnClickListener(v -> sendMessage("Suggest a simple breakfast."));
        btnPrompt2.setOnClickListener(v -> sendMessage("What can I cook using rice and vegetables?"));
        btnPrompt3.setOnClickListener(v -> sendMessage("Suggest a high-protein meal."));

        return view;
    }

    private void sendMessage(String messageText) {
        String time = getCurrentTime();
        chatList.add(new ChatMessageModel(messageText, true, time));
        adapter.notifyItemInserted(chatList.size() - 1);
        recyclerView.scrollToPosition(chatList.size() - 1);

        // Generate AI response
        String aiReply = AiRecommendationEngine.getAssistantResponse(messageText);
        chatList.add(new ChatMessageModel(aiReply, false, getCurrentTime()));
        adapter.notifyItemInserted(chatList.size() - 1);
        recyclerView.scrollToPosition(chatList.size() - 1);
    }

    private void startVoiceRecognition() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak your nutrition question...");
        try {
            speechLauncher.launch(intent);
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Speech recognition not supported on this device.", Toast.LENGTH_SHORT).show();
        }
    }

    private String getCurrentTime() {
        return new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
    }
}
