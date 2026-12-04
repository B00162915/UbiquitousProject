package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class adminDashboard extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        Button manageEvents = findViewById(R.id.manageEvents);

        manageEvents.setOnClickListener(v -> {
            Intent intent = new Intent(adminDashboard.this, ManageEvents.class);
            startActivity(intent);
        });
    }
}
