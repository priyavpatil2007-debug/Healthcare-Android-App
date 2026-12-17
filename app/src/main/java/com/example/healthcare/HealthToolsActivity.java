package com.example.healthcare;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HealthToolsActivity extends AppCompatActivity {

    private static final int GLASS_ML = 250;

    private EditText etHeight, etWeight, etSys, etDia, etSugar;
    private TextView txtBmi, txtBp, txtSugar, txtWater;
    private ProgressBar pbWater;
    private int goalMl = 2500;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_tools);
        UiUtil.setupHeader(this, "🧮 Health Tools");

        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        etSys = findViewById(R.id.etSys);
        etDia = findViewById(R.id.etDia);
        etSugar = findViewById(R.id.etSugar);
        txtBmi = findViewById(R.id.txtBmi);
        txtBp = findViewById(R.id.txtBp);
        txtSugar = findViewById(R.id.txtSugar);
        txtWater = findViewById(R.id.txtWater);
        pbWater = findViewById(R.id.pbWater);

        findViewById(R.id.btnBmi).setOnClickListener(v -> calcBmi());
        findViewById(R.id.btnBp).setOnClickListener(v -> checkBp());
        findViewById(R.id.btnSugar).setOnClickListener(v -> checkSugar());
        findViewById(R.id.btnWaterPlus).setOnClickListener(v -> changeWater(1));
        findViewById(R.id.btnWaterMinus).setOnClickListener(v -> changeWater(-1));

        updateWater();
    }

    private double num(EditText e) {
        try {
            return Double.parseDouble(e.getText().toString().trim());
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    // ----------------------------------------------------------------- BMI
    private void calcBmi() {
        double h = num(etHeight), w = num(etWeight);
        if (h < 50 || h > 250 || w < 10 || w > 300) {
            txtBmi.setText("Please enter a valid height (cm) and weight (kg).");
            return;
        }
        double m = h / 100.0;
        double bmi = w / (m * m);
        // Asian-Indian cut-offs (WHO Asia-Pacific)
        String cat, advice;
        if (bmi < 18.5) { cat = "Underweight"; advice = "Eat more protein and healthy calories (dal, eggs, milk, nuts). See a doctor if you are losing weight without trying."; }
        else if (bmi < 23) { cat = "Healthy weight ✅"; advice = "Great! Keep eating a balanced diet and stay active."; }
        else if (bmi < 25) { cat = "Overweight (risk zone)"; advice = "Walk 30-45 minutes daily and cut down sweets and fried food."; }
        else { cat = "Obese"; advice = "Losing 5-10% of weight lowers the risk of diabetes, BP and heart disease. Talk to a doctor about a plan."; }

        double lo = 18.5 * m * m, hi = 22.9 * m * m;
        txtBmi.setText(String.format(Locale.US, "BMI: %.1f  -  %s\nHealthy weight for your height: %.0f - %.0f kg\n%s", bmi, cat, lo, hi, advice));

        goalMl = (int) (Math.round(w * 35 / 250.0) * 250); // ~35 ml per kg, rounded to glasses
        if (goalMl < 1500) goalMl = 1500;
        if (goalMl > 4000) goalMl = 4000;
        updateWater();
    }

    // ------------------------------------------------------------------ BP
    private void checkBp() {
        double s = num(etSys), d = num(etDia);
        if (s < 60 || s > 300 || d < 30 || d > 200) {
            txtBp.setText("Please enter valid numbers, e.g. 120 and 80.");
            return;
        }
        String cat, advice;
        if (s > 180 || d > 120) {
            cat = "🚨 Hypertensive crisis";
            advice = "Sit down and rest. If you also have chest pain, severe headache, weakness or trouble speaking, call 108 now. Otherwise recheck after 5 minutes and see a doctor today.";
        } else if (s >= 140 || d >= 90) {
            cat = "High BP - Stage 2";
            advice = "See a doctor soon. You may need medicines. Cut salt and avoid tobacco.";
        } else if (s >= 130 || d >= 80) {
            cat = "High BP - Stage 1";
            advice = "Reduce salt, exercise daily and recheck regularly. Consult a doctor.";
        } else if (s >= 120) {
            cat = "Elevated";
            advice = "Lifestyle changes now can prevent high BP: less salt, more walking.";
        } else if (s < 90 || d < 60) {
            cat = "Low BP";
            advice = "Drink fluids and rise slowly. See a doctor if you feel dizzy or faint.";
        } else {
            cat = "Normal ✅";
            advice = "Keep it up. Check once a year (more often after age 40).";
        }
        txtBp.setText(String.format(Locale.US, "%.0f/%.0f mmHg  -  %s\n%s", s, d, cat, advice));
    }

    // --------------------------------------------------------------- Sugar
    private void checkSugar() {
        double v = num(etSugar);
        if (v < 20 || v > 800) {
            txtSugar.setText("Please enter a valid reading in mg/dL.");
            return;
        }
        boolean fasting = ((android.widget.RadioButton) findViewById(R.id.rbFasting)).isChecked();
        String cat, advice;
        if (v < 70) {
            cat = "🚨 Low sugar";
            advice = "If awake, take 3 teaspoons of sugar or glucose in water now and recheck in 15 minutes. If drowsy or confused, call 108.";
        } else if (fasting) {
            if (v < 100) { cat = "Normal ✅"; advice = "Fasting sugar is in the healthy range."; }
            else if (v < 126) { cat = "Pre-diabetes range"; advice = "Cut sweets, walk daily and get an HbA1c test."; }
            else { cat = "Diabetes range"; advice = "A reading of 126 or more needs confirmation - see a doctor for an HbA1c test."; }
        } else {
            if (v < 140) { cat = "Normal ✅"; advice = "Post-meal sugar is in the healthy range."; }
            else if (v < 200) { cat = "Pre-diabetes range"; advice = "Cut sweets, walk after meals and get an HbA1c test."; }
            else { cat = "Diabetes range"; advice = "A reading of 200 or more needs confirmation - see a doctor soon."; }
        }
        if (v > 300) advice += " Very high sugar with thirst, vomiting or drowsiness is an emergency - go to a hospital.";
        txtSugar.setText(String.format(Locale.US, "%.0f mg/dL (%s)  -  %s\n%s", v, fasting ? "fasting" : "after meal", cat, advice));
    }

    // --------------------------------------------------------------- Water
    private SharedPreferences prefs() {
        return getSharedPreferences("WATER", Context.MODE_PRIVATE);
    }

    private String today() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    private void changeWater(int delta) {
        int glasses = prefs().getInt(today(), 0) + delta;
        if (glasses < 0) glasses = 0;
        prefs().edit().putInt(today(), glasses).apply();
        updateWater();
    }

    private void updateWater() {
        int ml = prefs().getInt(today(), 0) * GLASS_ML;
        txtWater.setText(String.format(Locale.US, "%d / %d ml%s", ml, goalMl, ml >= goalMl ? "  🎉" : ""));
        pbWater.setProgress(Math.min(100, ml * 100 / goalMl));
    }
}
