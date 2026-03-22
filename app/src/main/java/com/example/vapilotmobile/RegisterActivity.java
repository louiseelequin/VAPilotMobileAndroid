package com.example.vapilotmobile;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPassword, etConfirmPassword;
    private AppCompatButton btnRegister;
    private TextView btnBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        // Initialize Views
        etFullName = findViewById(R.id.reg_fullname);
        etEmail = findViewById(R.id.reg_email);
        etPassword = findViewById(R.id.reg_password);
        etConfirmPassword = findViewById(R.id.reg_confirm_password);
        btnRegister = findViewById(R.id.register_btn);
        btnBackToLogin = findViewById(R.id.btn_back_to_login);

        // Back to Login Link
        btnBackToLogin.setOnClickListener(v -> finish()); // Isasara lang nito ang Register at babalik sa Login

        // Register Button Logic
        btnRegister.setOnClickListener(v -> {
            validateAndRegister();
        });
    }

    private void validateAndRegister() {
        String name = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();
        String confirmPass = etConfirmPassword.getText().toString();

        // 1. Basic Validation (Gaya ng sa HTML mo)
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(confirmPass)) {
            Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pass.length() < 8) {
            Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Dito papasok ang OTP flow mo (startOtpFlow)
        // Sa ngayon, mag-toast muna tayo para malaman kung working ang button
        Toast.makeText(this, "Sending OTP to " + email, Toast.LENGTH_LONG).show();

        // TODO: I-call ang iyong API dito gamit ang Retrofit o Volley
    }
}