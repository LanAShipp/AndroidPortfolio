package com.example.androidportfolio;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;

import com.example.androidportfolio.databinding.ActivityMainBinding;
import com.example.androidportfolio.databinding.SettingsActivityBinding;

public class SettingsActivity extends AppCompatActivity {
    private SettingsActivityBinding binding;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);


        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);

            binding = SettingsActivityBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());


        }
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);

        // Check dark mode
        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        boolean isSystemInDarkMode = currentNightMode == Configuration.UI_MODE_NIGHT_YES;

        // Setup theme toggle
        binding.themeToggle.setChecked(isSystemInDarkMode);

        binding.themeToggle.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sharedPreferences.edit().putBoolean("dark_mode", isChecked).apply();
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // Setup player name input
        String playerName = sharedPreferences.getString("player_name", "");
        binding.playerNameInput.setText(playerName);

        binding.savePlayerNameButton.setOnClickListener(v -> {
            String name = binding.playerNameInput.getText().toString().trim();
            sharedPreferences.edit().putString("player_name", name).apply();
            binding.playerNameStatus.setText("Name saved: " + name);
        });
    }
    // Handle back arrow click
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // closes current activity and returns to previous screen
        return true;
    }
}