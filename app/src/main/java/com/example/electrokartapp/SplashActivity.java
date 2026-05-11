package com.example.electrokartapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000; // 3 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.splashLogo);
        TextView tagline = findViewById(R.id.tagline);

        // ✅ Make visible
        logo.setVisibility(ImageView.VISIBLE);
        tagline.setVisibility(TextView.VISIBLE);

        // ✅ Load animations (make sure anim files exist)
        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in_scale);
        Animation taglineAnim = AnimationUtils.loadAnimation(this, R.anim.slide_up);

        // ✅ Start animations
        logo.startAnimation(logoAnim);
        tagline.startAnimation(taglineAnim);

        // ✅ Move to LoginActivity after delay (modern way)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DURATION);
    }
}