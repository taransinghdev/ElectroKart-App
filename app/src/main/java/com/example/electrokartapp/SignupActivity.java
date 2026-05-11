package com.example.electrokartapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.TextView;
import android.app.ProgressDialog;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;

public class SignupActivity extends AppCompatActivity {

    private EditText etEmail, etPassword, etConfirmPassword;
    private MaterialButton btnSignup;
    private TextView tvLogin;

    private FirebaseAuth auth;
    private FirebaseFirestore db;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // 🔐 Firebase init
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // ⏳ Progress Dialog
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Creating Account...");

        // 🔗 Bind UI
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);

        // 🔥 Signup Button
        btnSignup.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // ✅ Validation
            if (email.isEmpty()) {
                etEmail.setError("Enter email");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Invalid email");
                return;
            }

            if (password.length() < 6) {
                etPassword.setError("Password must be 6+ chars");
                return;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                return;
            }

            progressDialog.show();

            // 🔐 Firebase Signup
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            // 🔥 Get User ID
                            String userId = auth.getCurrentUser().getUid();

                            // 📦 Create user data
                            HashMap<String, Object> userMap = new HashMap<>();
                            userMap.put("email", email);

                            // 🔥 Save to Firestore
                            db.collection("users")
                                    .document(userId)
                                    .set(userMap)
                                    .addOnSuccessListener(unused -> {

                                        progressDialog.dismiss();

                                        Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show();

                                        // 🔐 Logout after signup
                                        auth.signOut();

                                        // 🔄 Go to Login
                                        startActivity(new Intent(this, LoginActivity.class));
                                        finish();
                                    })
                                    .addOnFailureListener(e -> {

                                        progressDialog.dismiss();

                                        Toast.makeText(this,
                                                "Firestore Error: " + e.getMessage(),
                                                Toast.LENGTH_LONG).show();
                                    });

                        } else {
                            progressDialog.dismiss();

                            Toast.makeText(this,
                                    "Signup Failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });

        // 🔄 Go to Login
        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}