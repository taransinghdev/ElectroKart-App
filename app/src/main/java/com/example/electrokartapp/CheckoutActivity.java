package com.example.electrokartapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {

    private TextView tvProductName, tvProductPrice;
    private Button btnPlaceOrder;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // 🔗 Connect XML
        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        // 📦 Get Data
        String name = getIntent().getStringExtra("productName");
        String price = getIntent().getStringExtra("productPrice");

        // 🛡 Safe Set
        if (name != null && !name.isEmpty()) {
            tvProductName.setText(name);
        } else {
            tvProductName.setText("Product Name");
        }

        if (price != null && !price.isEmpty()) {
            tvProductPrice.setText(price);
        } else {
            tvProductPrice.setText("₹0");
        }

        // 🛒 Place Order
        btnPlaceOrder.setOnClickListener(v -> {
            Toast.makeText(CheckoutActivity.this,
                    "Order Placed Successfully 🎉",
                    Toast.LENGTH_SHORT).show();
        });
    }
}