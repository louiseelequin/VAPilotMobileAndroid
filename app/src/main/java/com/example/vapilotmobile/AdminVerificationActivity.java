package com.example.vapilotmobile; // Siguraduhin na tugma ito sa iyong package name

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdminVerificationActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private RecyclerView recyclerView;
    // private VerificationAdapter adapter; // Kakailanganin mong gumawa ng adapter para dito
    // private List<VerificationModel> requestList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_verification);

        // Initialization ng mga Views
        drawerLayout = findViewById(R.id.drawer_layout);
        recyclerView = findViewById(R.id.recycler_verification_requests);
        ImageButton menuButton = findViewById(R.id.menu_button);
        Button btnDashboardTop = findViewById(R.id.btn_dashboard_top);

        // Setup para sa RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        /* Dito mo ilalagay ang setup ng iyong Adapter:
           requestList = new ArrayList<>();
           adapter = new VerificationAdapter(this, requestList);
           recyclerView.setAdapter(adapter);
        */

        // Menu Button Logic para sa Sidebar
        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            }
        });

        // Dashboard Button shortcut sa top right
        btnDashboardTop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Palitan ang AdminDashboardActivity.class kung iba ang pangalan ng dashboard mo
                // Intent intent = new Intent(AdminVerificationActivity.this, AdminDashboardActivity.class);
                // startActivity(intent);
                finish(); // O kaya i-finish lang ang current activity para bumalik sa dashboard
            }
        });

        // Function call para mag-load ng data (API o Firebase)
        loadVerificationRequests();
    }

    private void loadVerificationRequests() {
        // Halimbawa ng pag-fetch ng data:
        // Dito ka tatawag sa iyong backend o database para sa mga pending verification missions.
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}