package com.example.electrokartapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    ImageView ivProductImage;
    TextView tvName, tvPrice;
    RatingBar ratingBar;
    Button btnAddToCart, btnBuyNow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ✅ XML ka naam match hona chahiye
        setContentView(R.layout.activity_product_details);

        // 🔗 Connect Views
        ivProductImage = findViewById(R.id.ivProductImage);
        tvName = findViewById(R.id.tvProductName);
        tvPrice = findViewById(R.id.tvProductPrice);
        ratingBar = findViewById(R.id.ratingBar);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnBuyNow = findViewById(R.id.btnBuyNow);

        // 📦 Get Data from Intent
        String name = getIntent().getStringExtra("productName");
        String price = getIntent().getStringExtra("productPrice");
        int image = getIntent().getIntExtra("productImage", 0);
        float rating = getIntent().getFloatExtra("productRating", 4.0f);

        // ✅ Safe Set Data
        tvName.setText(name != null ? name : "Product Name");
        tvPrice.setText(price != null ? price : "₹0");
        ivProductImage.setImageResource(image != 0 ? image : R.drawable.ic_launcher_background);
        ratingBar.setRating(rating);

        // 🛒 ADD TO CART (🔥 FIXED)
        btnAddToCart.setOnClickListener(v -> {

            Product product = new Product(name, price, image, rating);

            // 🔥 MAIN LINE (cart me add karega)
            Cart.getInstance().addProduct(product);

            Toast.makeText(this,
                    (name != null ? name : "Product") + " added to cart 🛒",
                    Toast.LENGTH_SHORT).show();
        });

        // 💳 BUY NOW → Checkout Page
        btnBuyNow.setOnClickListener(v -> {
            Intent intent = new Intent(ProductDetailActivity.this, CheckoutActivity.class);
            intent.putExtra("productName", name);
            intent.putExtra("productPrice", price);
            intent.putExtra("productImage", image);
            startActivity(intent);
        });
    }
}