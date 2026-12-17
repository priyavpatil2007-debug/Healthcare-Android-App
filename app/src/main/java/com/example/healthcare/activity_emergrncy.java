package com.example.healthcare;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.Locale;

public class activity_emergrncy extends AppCompatActivity {

    private static final int REQ_LOCATION = 301;

    Button btnEmergency;
    View sosCircle, ambulanceCard;
    private String contactNumber = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergrncy);
        UiUtil.applyTopInset(findViewById(R.id.sosRoot));

        btnEmergency = findViewById(R.id.btnEmergency);
        sosCircle = findViewById(R.id.sosCircle);
        ambulanceCard = findViewById(R.id.ambulanceCard);

        Animation pulseAnimation = AnimationUtils.loadAnimation(this, R.anim.sos_pulse);
        sosCircle.startAnimation(pulseAnimation);
        Animation slideAnimation = AnimationUtils.loadAnimation(this, R.anim.card_slide);
        ambulanceCard.startAnimation(slideAnimation);

        btnEmergency.setOnClickListener(v -> UiUtil.dial(this, "108"));
        findViewById(R.id.btnCall112).setOnClickListener(v -> UiUtil.dial(this, "112"));


    }

    }