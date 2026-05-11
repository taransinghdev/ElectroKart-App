package com.example.electrokartapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {

    ImageView ivProductImage;
    TextView tvProductName, tvProductPrice;
    RatingBar ratingBar;
    Button btnAddToCart, btnBuyNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        ivProductImage = findViewById(R.id.ivProductImage);
        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        ratingBar = findViewById(R.id.ratingBar);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnBuyNow = findViewById(R.id.btnBuyNow);

        // 📦 Get Data
        String name = getIntent().getStringExtra("productName");
        String price = getIntent().getStringExtra("productPrice");
        int image = getIntent().getIntExtra("productImage", 0);
        float rating = getIntent().getFloatExtra("productRating", 4.0f);

        // 🛡 Safe Set (IMPORTANT)
        tvProductName.setText(name != null ? name : "Product Name");
        tvProductPrice.setText(price != null ? price : "₹0");
        ivProductImage.setImageResource(image != 0 ? image : R.drawable.ic_launcher_background);

        ratingBar.setRating(rating);

        // 🛒 Add to Cart
        btnAddToCart.setOnClickListener(v -> {
            Toast.makeText(this, (name != null ? name : "Product") + " added to cart 🛒", Toast.LENGTH_SHORT).show();
        });

        // 💳 Buy Now
        btnBuyNow.setOnClickListener(v -> {
            Intent intent = new Intent(ProductDetailsActivity.this, CheckoutActivity.class);
            intent.putExtra("productName", name);
            intent.putExtra("productPrice", price);
            intent.putExtra("productImage", image);
            startActivity(intent);
        });
    }
}