package com.example.pizzariafoodapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


public class DetailActivity extends AppCompatActivity {
    private TextView pizzaNameTextView, totalPriceTextView;
    private RadioGroup sizeRadioGroup;
    private CheckBox cheeseCheckBox, oliveCheckBox, pineappleCheckBox, capsicumCheckBox;
    private Button addToCartButton;
    private ImageView pizzaImageView;
    private double basePrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Initialize views
        pizzaNameTextView = findViewById(R.id.pizzaNameTextView);
        totalPriceTextView = findViewById(R.id.totalPriceTextView);
        sizeRadioGroup = findViewById(R.id.sizeRadioGroup);
        cheeseCheckBox = findViewById(R.id.cheeseCheckBox);
        oliveCheckBox = findViewById(R.id.oliveCheckBox);
        pineappleCheckBox = findViewById(R.id.pineappleCheckBox);
        capsicumCheckBox = findViewById(R.id.capsicumCheckBox);
        addToCartButton = findViewById(R.id.addToCartButton);
        pizzaImageView = findViewById(R.id.pizzaImageView);

        // Get data from the intent
        String pizzaName = getIntent().getStringExtra("pizzaName");
        if (pizzaName == null) pizzaName = "Unknown Pizza";
        basePrice = getIntent().getDoubleExtra("basePrice", 0);
        if (basePrice == -1) basePrice = 15.0;
        int imageResId = getIntent().getIntExtra("imageResId", 0);
        if (imageResId == 0) imageResId = R.drawable.pepperoni_pizza;

        // Set pizza name and image
        pizzaNameTextView.setText(pizzaName);
        pizzaImageView.setImageResource(imageResId);

        // Update total price initially
        updateTotalPrice();

        // Listeners for size and add-ons changes
        sizeRadioGroup.setOnCheckedChangeListener((group, checkedId) -> updateTotalPrice());
        cheeseCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPrice());
        oliveCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPrice());
        pineappleCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPrice());
        capsicumCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPrice());

        // Add to cart button click listener
        String finalPizzaName = pizzaName;
        int finalImageResId = imageResId;
        addToCartButton.setOnClickListener(v -> {
            // Get selected size
            int selectedSizeId = sizeRadioGroup.getCheckedRadioButtonId();
            RadioButton selectedSize = findViewById(selectedSizeId);
            String size = selectedSize.getText().toString();

            // Calculate total price
            double totalPrice = calculateTotalPrice();

            // Add item to cart
            Cart.getInstance().addItem(new CartItem(finalPizzaName, size, totalPrice, finalImageResId));

            // Show confirmation message
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show();

            // Finish the activity and go back to the menu
            finish();
        });
    }

    // Update the total price based on size and add-ons
    private void updateTotalPrice() {
        double totalPrice = calculateTotalPrice();
        totalPriceTextView.setText(String.format("Total: RM%.2f", totalPrice));
    }

    // Calculate the total price
    private double calculateTotalPrice() {
        double total = basePrice;

        // Add price based on size
        int selectedSizeId = sizeRadioGroup.getCheckedRadioButtonId();
        if (selectedSizeId == R.id.mediumRadioButton) {
            total += 2; // Medium costs RM2 more
        } else if (selectedSizeId == R.id.largeRadioButton) {
            total += 4; // Large costs RM4 more
        }

        // Add price for add-ons
        if (cheeseCheckBox.isChecked()) total += 1;
        if (oliveCheckBox.isChecked()) total += 1.5;
        if (pineappleCheckBox.isChecked()) total += 2;
        if (capsicumCheckBox.isChecked()) total += 1.5;

        return total;
    }
}