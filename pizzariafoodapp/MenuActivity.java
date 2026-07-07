package com.example.pizzariafoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {
    private RecyclerView menuRecyclerView;
    private MenuAdapter menuAdapter;
    private List<MenuItem> menuItems;
    private Button goToCartButton;
    private Button backButton; // Add back button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Initialize RecyclerView and Adapter
        menuRecyclerView = findViewById(R.id.menuRecyclerView);
        menuRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Add menu items
        menuItems = new ArrayList<>();
        menuItems.add(new MenuItem("Pepperoni Pizza", 15.00, R.drawable.pepperoni_pizza));
        menuItems.add(new MenuItem("Hawaiian Pizza", 16.00, R.drawable.hawaiian_pizza));
        menuItems.add(new MenuItem("Full Cheese Pizza", 14.00, R.drawable.full_cheese_pizza));
        menuItems.add(new MenuItem("BBQ Pizza", 17.00, R.drawable.bbq_pizza));
        menuItems.add(new MenuItem("Supreme Pizza", 18.00, R.drawable.supreme_pizza));
        menuItems.add(new MenuItem("Veggie Pizza", 15.00, R.drawable.veggie_pizza));

        menuAdapter = new MenuAdapter(menuItems, this);
        menuRecyclerView.setAdapter(menuAdapter);

        // Initialize buttons
        goToCartButton = findViewById(R.id.goToCartButton);
        backButton = findViewById(R.id.backButton); // Initialize back button

        // Set click listener for "Go to Cart" button
        goToCartButton.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, CartActivity.class);
            startActivity(intent);
        });

        // Set click listener for "Back" button
        backButton.setOnClickListener(v -> {
            // Navigate back to FirstPage
            Intent intent = new Intent(MenuActivity.this, FirstPage.class);
            startActivity(intent);
            finish(); // Optional: Close the current activity
        });
    }
}