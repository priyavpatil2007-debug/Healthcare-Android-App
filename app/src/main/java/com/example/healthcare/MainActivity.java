package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.cardview.widget.CardView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.messaging.FirebaseMessaging;

public class MainActivity extends AppCompatActivity {

    MaterialButton btnLogin, btnRegister, btnAsha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // already logged in -> go straight to the app
        try {
            if (com.google.firebase.auth.FirebaseAuth.getInstance().getCurrentUser() != null) {
                startActivity(new Intent(this, BottomNavigation.class));
                finish();
                return;
            }
        } catch (Exception ignored) {
        }

        setContentView(R.layout.activity_main);
        CardView logoCard = findViewById(R.id.logoCard);

        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.logo_animation);

        logoCard.startAnimation(logoAnim);
        // Initialize Buttons

        btnRegister = findViewById(R.id.btnRegister);

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        return;
                    }

                    String token = task.getResult();
                    Log.d("FCM_TOKEN", token);
                });
        // Login Button Click
        findViewById(R.id.btnLogin).setOnClickListener(view ->
                startActivity(new Intent(MainActivity.this, LoginActivity.class)));


        // Register Button Click
        btnRegister.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });

        // ASHA Button Click

    }

}