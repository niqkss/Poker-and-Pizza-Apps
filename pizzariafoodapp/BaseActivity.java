// BaseActivity.java
package com.example.pizzariafoodapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySavedBrightness();
    }

    protected void applySavedBrightness() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        float brightness = prefs.getFloat("brightness", 0.5f); // Default to 50% brightness

        WindowManager.LayoutParams layout = getWindow().getAttributes();
        layout.screenBrightness = brightness;
        getWindow().setAttributes(layout);
    }
}
