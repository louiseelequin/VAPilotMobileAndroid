package com.example.vapilotmobile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

public class AdminDashboardActivity extends AppCompatActivity {

    private DrawerLayout drawer;
    private ImageButton menu;

    private TextView navDashboard, navRequests, navOrders, navCompleted, navLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Initialize DrawerLayout and menu button
        drawer = findViewById(R.id.drawer_layout);
        menu = findViewById(R.id.menu_button);

        menu.setOnClickListener(v -> drawer.openDrawer(Gravity.LEFT));

        // Initialize sidebar nav items
        navDashboard = findViewById(R.id.nav_dashboard);
        navRequests = findViewById(R.id.nav_requests);
        navOrders = findViewById(R.id.nav_orders);
        navCompleted = findViewById(R.id.nav_completed);
        navLogout = findViewById(R.id.nav_logout);

        // Set active nav item
        setActiveNavItem(navDashboard);

        // Navigation logic
        navRequests.setOnClickListener(v -> {
            // startActivity(new Intent(this, AdminOrderRequestActivity.class));
        });

        navLogout.setOnClickListener(v -> logout());
    }

    private void setActiveNavItem(TextView activeItem) {
        // Reset all nav items
        resetNavItems();

        // Set active style
        activeItem.setBackgroundResource(R.drawable.nav_item_active_bg);
        activeItem.setTextColor(Color.parseColor("#7a00ff"));
        activeItem.setTypeface(null, android.graphics.Typeface.BOLD);
    }

    private void resetNavItems() {
        TextView[] items = {navDashboard, navRequests, navOrders, navCompleted, navLogout};
        for (TextView item : items) {
            if (item != null) {
                item.setBackgroundColor(Color.TRANSPARENT);
                item.setTextColor(Color.WHITE);
                item.setTypeface(null, android.graphics.Typeface.NORMAL);
            }
        }
    }

    private void logout() {
        SharedPreferences prefs = getSharedPreferences("va_pilot_prefs", MODE_PRIVATE);
        prefs.edit().clear().apply();

        Intent intent = new Intent(this, MainActivity.class); // Login activity
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

