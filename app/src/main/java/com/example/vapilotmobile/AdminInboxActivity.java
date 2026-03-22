package com.example.vapilotmobile; // Siguraduhin na tama ang package name mo

import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AdminInboxActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_inbox);

        drawerLayout = findViewById(R.id.drawer_layout);
        ImageButton menuButton = findViewById(R.id.menu_button);
        RecyclerView recyclerView = findViewById(R.id.recycler_customers);

        // Setup Sidebar
        menuButton.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        // Dito mo ikakabit yung adapter mo mamaya
    }
}