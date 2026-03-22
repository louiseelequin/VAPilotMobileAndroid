package com.example.vadmin; // Palitan ayon sa package name mo

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdminCompletedActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private RecyclerView recyclerView;
    private CompletedOrderAdapter adapter;
    private List<OrderModel> completedOrdersList; // Siguraduhin na may OrderModel ka na

    @Override
    protected void Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_completed);

        drawerLayout = findViewById(R.id.drawer_layout);
        recyclerView = findViewById(R.id.recycler_completed_orders);
        ImageButton menuButton = findViewById(R.id.menu_button);

        // Layout Manager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize List & Adapter
        completedOrdersList = new ArrayList<>();
        adapter = new CompletedOrderAdapter(this, completedOrdersList);
        recyclerView.setAdapter(adapter);

        // Sidebar Menu Trigger
        menuButton.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // Dito mo tatawagin yung function para mag-fetch ng data (halimbawa: Retrofit o Firebase)
        fetchCompletedMissions();
    }

    private void fetchCompletedMissions() {
        // Sample static data para makita mo yung UI
        // Sa actual app, dito ka mag-loop ng data galing sa API mo
        // completedOrdersList.add(new OrderModel("MSR-1002", "John Doe", "₱1,500", "Completed"));
        // adapter.notifyDataSetChanged();
    }
}