package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    TextInputEditText etEmail, etPassword, etName, etAge, etVillage, etEmergency;
    Spinner spGender, spDisease;
    MaterialButton btnContinue;

    FirebaseAuth mAuth;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // 1️⃣ Check if user is already logged in
        if (mAuth.getCurrentUser() != null) {
            // User already registered/logged in, open BottomNavigation directly
            startActivity(new Intent(RegisterActivity.this, BottomNavigation.class));
            finish(); // close RegisterActivity
            return;
        }

        // Show registration layout
        setContentView(R.layout.activity_register);

        // Initialize Firebase Database
        databaseReference = FirebaseDatabase.getInstance().getReference("Patients");

        // Initialize Views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etVillage = findViewById(R.id.etVillage);
        etEmergency = findViewById(R.id.etEmergency);

        spGender = findViewById(R.id.spGender);
        spDisease = findViewById(R.id.spDisease);
        btnContinue = findViewById(R.id.btnContinue);

        // Spinner Data
        String[] genderList = {"Select Gender", "Male", "Female", "Other"};
        spGender.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, genderList));

        String[] diseaseList = {"Select Disease", "None", "Diabetes", "BP", "Heart Disease", "Asthma", "Kidney Disease", "Thyroid", "TB", "Anemia", "Cancer", "Other"};
        spDisease.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, diseaseList));

        // Continue button click
        btnContinue.setOnClickListener(view -> registerUser());
    }

    private void registerUser() {
        // Get input values
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String age = etAge.getText().toString().trim();
        String village = etVillage.getText().toString().trim();
        String emergency = etEmergency.getText().toString().trim();
        String gender = spGender.getSelectedItem().toString();
        String disease = spDisease.getSelectedItem().toString();

        // Validation
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password) ||
                TextUtils.isEmpty(name) || TextUtils.isEmpty(age) ||
                TextUtils.isEmpty(village) || TextUtils.isEmpty(emergency)) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        if (gender.equals("Select Gender") || disease.equals("Select Disease")) {
            Toast.makeText(this, "Please select Gender and Disease", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create Firebase User
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        String userId = mAuth.getCurrentUser().getUid();

                        Patientmodel patient = new Patientmodel(
                                name, age, gender, village,
                                disease, emergency, email
                        );

                        databaseReference.child(userId).setValue(patient);
                        LocalProfile.save(this, name, age, gender, village, disease, emergency, email);

                        Toast.makeText(this, "Registration Successful ✅", Toast.LENGTH_LONG).show();

                        // Open BottomNavigation and finish RegisterActivity
                        startActivity(new Intent(RegisterActivity.this, BottomNavigation.class));
                        finish();

                    } else {
                        Toast.makeText(this,
                                "Error: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}