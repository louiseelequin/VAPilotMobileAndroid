package com.example.vapilotmobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;

public class AdminOrdersActivity extends AppCompatActivity {

    private FrameLayout modalContainer;
    private Button btnCloseModal, btnVerify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_orders);

        modalContainer = findViewById(R.id.modal_container);
        btnCloseModal = findViewById(R.id.btn_close_modal);
        btnVerify = findViewById(R.id.btn_verify_funds);

        // Logic to show modal (Example)
        // In a real app, this would be inside your RecyclerView Adapter
        findViewById(R.id.menu_button).setOnClickListener(v -> {
            showPaymentModal();
        });

        btnCloseModal.setOnClickListener(v -> modalContainer.setVisibility(View.GONE));

        btnVerify.setOnClickListener(v -> {
            // Add your API call here to update status to "Payment Verified"
            modalContainer.setVisibility(View.GONE);
        });
    }

    private void showPaymentModal() {
        modalContainer.setVisibility(View.VISIBLE);
    }
}