package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private MaterialButton btnLogin;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        UiUtil.applyTopInset(findViewById(R.id.loginRoot));

        auth = FirebaseAuth.getInstance();
        etEmail = findViewById(R.id.etLoginEmail);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnDoLogin);

        btnLogin.setOnClickListener(v -> login());
        findViewById(R.id.btnForgot).setOnClickListener(v -> resetPassword());
        findViewById(R.id.btnGoRegister).setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });
    }

    private void login() {
        String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();
        String pass = etPassword.getText() == null ? "" : etPassword.getText().toString();

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }
        if (TextUtils.isEmpty(pass)) {
            etPassword.setError("Enter your password");
            return;
        }

        btnLogin.setEnabled(false);
        btnLogin.setText("Logging in...");
        auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener(task -> {
            if (!task.isSuccessful()) {
                btnLogin.setEnabled(true);
                btnLogin.setText("Log in");
                String msg = task.getException() != null ? task.getException().getMessage() : "Login failed";
                Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
                return;
            }
            cacheProfileThenOpen();
        });
    }

    private void cacheProfileThenOpen() {
        if (auth.getCurrentUser() == null) {
            openApp();
            return;
        }
        FirebaseDatabase.getInstance().getReference("Patients").child(auth.getCurrentUser().getUid())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot s) {
                        if (s.exists()) {
                            LocalProfile.save(LoginActivity.this,
                                    s.child("name").getValue(String.class),
                                    s.child("age").getValue(String.class),
                                    s.child("gender").getValue(String.class),
                                    s.child("village").getValue(String.class),
                                    s.child("disease").getValue(String.class),
                                    s.child("emergency").getValue(String.class),
                                    s.child("email").getValue(String.class));
                        }
                        openApp();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        openApp();
                    }
                });
    }

    private void openApp() {
        Intent i = new Intent(this, BottomNavigation.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
        finish();
    }

    private void resetPassword() {
        String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter your email first");
            return;
        }
        auth.sendPasswordResetEmail(email).addOnCompleteListener(t -> Toast.makeText(this,
                t.isSuccessful() ? "Password reset email sent" : "Could not send reset email",
                Toast.LENGTH_LONG).show());
    }
}
