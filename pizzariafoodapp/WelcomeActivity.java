package com.example.pizzariafoodapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzariafoodapp.databinding.ActivityWelcomeBinding;

public class WelcomeActivity extends BaseActivity {

    private ActivityWelcomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWelcomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set custom font for both buttons
        Typeface typeface = Typeface.createFromAsset(getAssets(), "PlayfairDisplay-Regular.otf");
        binding.playButton.setTypeface(typeface);
        binding.exitButton.setTypeface(typeface); // New

        // Set click listeners
        binding.playButton.setOnClickListener(v -> onPlayButtonClicked());
        binding.exitButton.setOnClickListener(v -> onExitButtonClicked()); // New
    }

    private void onPlayButtonClicked() {
        startActivity(new Intent(this, PlayerNameActivity.class));
    }

    // New exit button handler
    private void onExitButtonClicked() {
        startActivity(new Intent(this, FirstPage.class));
        finish(); // Optional: Close current activity if needed
    }
}