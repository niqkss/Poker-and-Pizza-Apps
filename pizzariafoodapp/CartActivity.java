package com.example.pizzariafoodapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.List;

public class CartActivity extends AppCompatActivity {
    private RecyclerView cartRecyclerView;
    private CartAdapter cartAdapter;
    private TextView totalPriceTextView;
    private Button checkoutButton;
    private DatabaseReference databaseReference;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Initialize Firebase Auth and Database
        mAuth = FirebaseAuth.getInstance();
        String databaseUrl = "https://pizzaria-31a01-default-rtdb.firebaseio.com/";
        databaseReference = FirebaseDatabase.getInstance(databaseUrl).getReference("orders");

        // Initialize views
        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        totalPriceTextView = findViewById(R.id.totalPriceTextView);
        checkoutButton = findViewById(R.id.checkoutButton);

        // Set up RecyclerView
        List<CartItem> cartItems = Cart.getInstance().getItems();
        cartAdapter = new CartAdapter(cartItems, this);
        cartRecyclerView.setAdapter(cartAdapter);
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this)); // Set LayoutManager

        // Calculate and display total price
        double totalPrice = calculateTotalPrice();
        totalPriceTextView.setText(String.format("Total: RM%.2f", totalPrice));

        // Checkout button click listener
        checkoutButton.setOnClickListener(v -> {
            if (mAuth.getCurrentUser() != null) {
                String userId = mAuth.getCurrentUser().getUid();
                saveOrderToFirebase(userId, cartItems);
            } else {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Calculate total price
    private double calculateTotalPrice() {
        double total = 0;
        for (CartItem item : Cart.getInstance().getItems()) {
            total += item.getTotalPrice();
        }
        return total;
    }

    // Save order to Firebase
    private void saveOrderToFirebase(String userId, List<CartItem> cartItems) {
        String orderId = databaseReference.push().getKey(); // Generate a unique order ID
        if (orderId != null) {
            for (CartItem item : cartItems) {
                databaseReference.child(userId).child(orderId).child("items").push().setValue(item.toMap());
            }
            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_SHORT).show();
            Cart.getInstance().clearCart();
            finish(); // Close the cart activity
        } else {
            Toast.makeText(this, "Failed to place order", Toast.LENGTH_SHORT).show();
        }
    }
}