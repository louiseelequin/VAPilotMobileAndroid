package com.example.vapilotmobile;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class VerifyOtpActivity extends AppCompatActivity {

    private EditText[] otpInputs;
    private AppCompatButton verifyBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        verifyBtn = findViewById(R.id.verify_btn);

        // I-collect lahat ng OTP boxes
        otpInputs = new EditText[]{
                findViewById(R.id.otp_1), findViewById(R.id.otp_2),
                findViewById(R.id.otp_3), findViewById(R.id.otp_4),
                findViewById(R.id.otp_5), findViewById(R.id.otp_6)
        };

        setupOtpInputs();

        verifyBtn.setOnClickListener(v -> {
            String fullOtp = "";
            for (EditText et : otpInputs) fullOtp += et.getText().toString();

            if (fullOtp.length() < 6) {
                Toast.makeText(this, "Please enter complete OTP", Toast.LENGTH_SHORT).show();
            } else {
                // Dito mo i-call yung backend mo: http://127.0.0.1:5000/api/auth/register
                Toast.makeText(this, "Verifying: " + fullOtp, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupOtpInputs() {
        for (int i = 0; i < 6; i++) {
            final int index = i;
            otpInputs[i].addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @Override
                public void afterTextChanged(Editable s) {
                    if (s.length() == 1 && index < 5) {
                        otpInputs[index + 1].requestFocus(); // Lipat sa next box
                    } else if (s.length() == 0 && index > 0) {
                        otpInputs[index - 1].requestFocus(); // Balik sa previous kung binura
                    }
                }
            });
        }
    }
}