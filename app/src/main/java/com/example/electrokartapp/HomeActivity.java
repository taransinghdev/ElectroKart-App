package com.example.electrokartapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class HomeActivity extends AppCompatActivity {

    private EditText etSearch;
    private LinearLayout mobileCard, tvCard, fridgeCard, washingCard;
    private Button btnGoToCart;

    private TextView tvUserEmail;
    private MaterialButton btnLogout, btnOrders; // 🔥 NEW

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 🔐 Firebase init
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // 🔗 Bind UI
        etSearch = findViewById(R.id.etSearch);

        mobileCard = findViewById(R.id.cardMobile);
        tvCard = findViewById(R.id.cardTV);
        fridgeCard = findViewById(R.id.cardFridge);
        washingCard = findViewById(R.id.cardWashing);

        btnGoToCart = findViewById(R.id.btnGoToCart);

        tvUserEmail = findViewById(R.id.tvUserEmail);
        btnLogout = findViewById(R.id.btnLogout);
        btnOrders = findViewById(R.id.btnOrders); // 🔥 NEW

        // 👤 Check User Login
        FirebaseUser user = auth.getCurrentUser();

        if (user == null) {
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
            return;
        }

        String userId = user.getUid();

        // 🔥 Fetch user data
        db.collection("users").document(userId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (documentSnapshot.exists()) {
                        String email = documentSnapshot.getString("email");

                        if (email != null) {
                            tvUserEmail.setText("Welcome: " + email);
                        } else {
                            tvUserEmail.setText(user.getEmail());
                        }

                    } else {
                        tvUserEmail.setText(user.getEmail());
                    }
                })
                .addOnFailureListener(e -> {
                    tvUserEmail.setText(user.getEmail());
                    Toast.makeText(this, "Error loading user", Toast.LENGTH_SHORT).show();
                });

        // 🔍 Search
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            String query = etSearch.getText().toString().trim();
            if (!query.isEmpty()) {
                Toast.makeText(HomeActivity.this, "Searching: " + query, Toast.LENGTH_SHORT).show();
            }
            return false;
        });

        // 🛒 Category Clicks
        mobileCard.setOnClickListener(v -> openCategory("mobile"));
        tvCard.setOnClickListener(v -> openCategory("tv"));
        fridgeCard.setOnClickListener(v -> openCategory("fridge"));
        washingCard.setOnClickListener(v -> openCategory("washing"));

        // 🛒 Cart Button
        btnGoToCart.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, CartActivity.class));
        });

        // 🔥 ORDER HISTORY BUTTON
        btnOrders.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, com.example.electrokartapp.OrderHistoryActivity.class));
        });

        // 🔐 Logout
        btnLogout.setOnClickListener(v -> {
            auth.signOut();
            Toast.makeText(HomeActivity.this, "Logged out", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void openCategory(String categoryName) {
        Intent intent = new Intent(HomeActivity.this, ProductListActivity2.class);
        intent.putExtra("category", categoryName);
        startActivity(intent);
    }
}