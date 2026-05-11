package com.example.electrokartapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    CartAdapter adapter;
    TextView tvTotalPrice;
    Button btnCheckout;

    List<Product> cartList;

    FirebaseFirestore db;
    FirebaseAuth auth;

    double totalAmount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.recyclerCart);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cartList = new ArrayList<>();
        adapter = new CartAdapter(cartList);
        recyclerView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        loadCartFromFirebase();

        // 🛒 Checkout
        btnCheckout.setOnClickListener(v -> {

            if (auth.getCurrentUser() == null) {
                Toast.makeText(this, "Login first", Toast.LENGTH_SHORT).show();
                return;
            }

            String userId = auth.getCurrentUser().getUid();

            db.collection("users")
                    .document(userId)
                    .collection("cart")
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {

                        if (queryDocumentSnapshots.isEmpty()) {
                            Toast.makeText(this, "Cart empty!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // 🔥 ORDER DATA
                        HashMap<String, Object> order = new HashMap<>();
                        order.put("total", totalAmount);
                        order.put("timestamp", System.currentTimeMillis());

                        List<HashMap<String, Object>> items = new ArrayList<>();

                        for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {

                            HashMap<String, Object> item = new HashMap<>();
                            item.put("name", doc.getString("name"));
                            item.put("price", doc.getString("price"));
                            item.put("rating", doc.getDouble("rating"));

                            items.add(item);
                        }

                        order.put("items", items);

                        // 🔥 SAVE ORDER
                        db.collection("users")
                                .document(userId)
                                .collection("orders")
                                .add(order)
                                .addOnSuccessListener(documentReference -> {

                                    // 🔥 CLEAR CART AFTER ORDER
                                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                                        doc.getReference().delete();
                                    }

                                    Toast.makeText(this, "Order Placed 🎉", Toast.LENGTH_SHORT).show();

                                    cartList.clear();
                                    adapter.notifyDataSetChanged();
                                    tvTotalPrice.setText("Total: ₹0");

                                })
                                .addOnFailureListener(e -> {
                                    Toast.makeText(this, "Order Failed", Toast.LENGTH_SHORT).show();
                                });

                    });
        });
    }

    // 🔥 LOAD CART
    private void loadCartFromFirebase() {

        if (auth.getCurrentUser() == null) return;

        String userId = auth.getCurrentUser().getUid();

        db.collection("users")
                .document(userId)
                .collection("cart")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    cartList.clear();
                    totalAmount = 0;

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {

                        String name = doc.getString("name");
                        String price = doc.getString("price");
                        Double ratingDouble = doc.getDouble("rating");

                        float rating = ratingDouble != null ? ratingDouble.floatValue() : 0f;

                        int image = R.drawable.ic_launcher_foreground;

                        Product product = new Product(name, price, image, rating);
                        cartList.add(product);

                        // 💰 total calculate
                        if (price != null) {
                            String priceStr = price.replace("₹", "").replace(",", "");
                            totalAmount += Double.parseDouble(priceStr);
                        }
                    }

                    adapter.notifyDataSetChanged();
                    tvTotalPrice.setText("Total: ₹" + totalAmount);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error loading cart", Toast.LENGTH_SHORT).show();
                });
    }
}