package com.example.healthcare;

import android.animation.ObjectAnimator;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity {

    ImageView imgLogo;
    TextView txtAppName, txtTagline;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        imgLogo = findViewById(R.id.imgLogo);
        txtAppName = findViewById(R.id.txtAppName);
        txtTagline = findViewById(R.id.txtTagline);

        startAnimations();

        // Move to Main Activity after 3 seconds
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashScreenActivity.this, MainActivity.class);
            startActivity(intent);

            // Add animation here
            overridePendingTransition(R.anim.slide_in_right, R.anim.fade_out);

            finish();
        }, 3000);
    }

    private void startAnimations() {

        // Initial state
        imgLogo.setAlpha(0f);
        imgLogo.setScaleX(0.95f);
        imgLogo.setScaleY(0.95f);

        // Soft Fade + Small Zoom
        imgLogo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1200)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // App Name Fade
        txtAppName.setAlpha(0f);
        txtTagline.setAlpha(0f);

        txtAppName.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(800)
                .start();

        txtTagline.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(1200)
                .start();
    }
}