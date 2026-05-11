package com.example.electrokartapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    List<Product> productList;

    FirebaseFirestore db;
    FirebaseAuth auth;

    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Product product = productList.get(position);

        holder.name.setText(product.getName());
        holder.price.setText(product.getPrice());
        holder.image.setImageResource(product.getImage());
        holder.ratingBar.setRating(product.getRating());

        // 🔥 OPEN DETAIL PAGE
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), ProductDetailActivity.class);

            intent.putExtra("productName", product.getName());
            intent.putExtra("productPrice", product.getPrice());
            intent.putExtra("productImage", product.getImage());
            intent.putExtra("productRating", product.getRating());

            v.getContext().startActivity(intent);
        });

        // 🔥 LONG CLICK = ADD TO CART (🔥 EASY TRICK)
        holder.itemView.setOnLongClickListener(v -> {

            if (auth.getCurrentUser() == null) {
                Toast.makeText(v.getContext(), "Login first", Toast.LENGTH_SHORT).show();
                return true;
            }

            String userId = auth.getCurrentUser().getUid();

            HashMap<String, Object> cartItem = new HashMap<>();
            cartItem.put("name", product.getName());
            cartItem.put("price", product.getPrice());
            cartItem.put("rating", product.getRating());

            db.collection("users")
                    .document(userId)
                    .collection("cart")
                    .add(cartItem)
                    .addOnSuccessListener(doc -> {
                        Toast.makeText(v.getContext(), "Added to Cart 🛒", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(v.getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price;
        ImageView image;
        RatingBar ratingBar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.tvProductName);
            price = itemView.findViewById(R.id.tvProductPrice);
            image = itemView.findViewById(R.id.imgProduct);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}