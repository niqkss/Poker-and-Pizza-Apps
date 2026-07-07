package com.example.pizzariafoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FirstPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_page);

        Button gameButton = findViewById(R.id.buttonGame);
        Button appButton = findViewById(R.id.buttonApp);

        gameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent intent = new Intent(FirstPage.this, WelcomeActivity.class);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(FirstPage.this, "Game app not installed or incorrect activity name", Toast.LENGTH_SHORT).show();
                }
            }
        });

        appButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    Intent intent = new Intent(FirstPage.this, MainActivity.class);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(FirstPage.this, "Mobile app not installed or incorrect activity name", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
