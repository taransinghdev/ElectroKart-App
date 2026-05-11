package com.example.electrokartapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class ProductListActivity2 extends AppCompatActivity {

    RecyclerView recyclerView;
    ProductAdapter adapter;
    List<Product> productList;
    TextView tvCategoryTitle;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list2);

        recyclerView = findViewById(R.id.recyclerProducts);
        tvCategoryTitle = findViewById(R.id.tvCategoryTitle);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        productList = new ArrayList<>();
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        // 🔹 Get category
        String category = getIntent().getStringExtra("category");

        if (category != null) {
            tvCategoryTitle.setText(category.toUpperCase());
            loadProductsFromFirebase(category);
        }
    }

    // 🔥 FIREBASE FUNCTION
    private void loadProductsFromFirebase(String category) {

        db.collection("products")
                .whereEqualTo("category", category)
                .get()
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        productList.clear();

                        for (QueryDocumentSnapshot doc : task.getResult()) {

                            String name = doc.getString("name");
                            String price = doc.getString("price");
                            Double ratingDouble = doc.getDouble("rating");

                            float rating = ratingDouble != null ? ratingDouble.floatValue() : 0f;

                            // ⚠️ Image abhi static rakhte hai (baad me Firebase Storage karenge)
                            int image = R.drawable.ic_launcher_foreground;

                            productList.add(new Product(name, price, image, rating));
                        }

                        adapter.notifyDataSetChanged();

                    } else {
                        Toast.makeText(this, "Error loading products", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}