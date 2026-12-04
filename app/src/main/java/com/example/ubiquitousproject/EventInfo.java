package com.example.ubiquitousproject;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EventInfo extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_info);

        TextView title = findViewById(R.id.infoTitle);
        TextView category = findViewById(R.id.infoCategory);
        TextView desc = findViewById(R.id.infoDesc);
        TextView startDate = findViewById(R.id.infoStartDate);
        TextView endDate = findViewById(R.id.infoEndDate);
        TextView recurrence = findViewById(R.id.infoRecurrence);
        TextView partner = findViewById(R.id.infoPartner);
        TextView contactEmail = findViewById(R.id.infoContactEmail);
        TextView venue = findViewById(R.id.infoVenue);
        TextView address = findViewById(R.id.infoAddress);
        TextView eircode = findViewById(R.id.infoEircode);
        TextView area = findViewById(R.id.infoArea);
        TextView coordinates = findViewById(R.id.infoCoordinates);
        TextView capacity = findViewById(R.id.infoCapacity);
        TextView isFree = findViewById(R.id.infoIsFree);
        TextView accessibility = findViewById(R.id.infoAccessibility);

        title.setText(getIntent().getStringExtra("title"));
        category.setText(getIntent().getStringExtra("category"));
        desc.setText(getIntent().getStringExtra("desc"));

        startDate.setText("Starts: " + getIntent().getStringExtra("start"));
        endDate.setText("Ends: " + getIntent().getStringExtra("end"));
        recurrence.setText("Recurrence :" + getIntent().getStringExtra("recurrence"));

        partner.setText("Host: " +getIntent().getStringExtra("partner"));
        contactEmail.setText("Contact: " + getIntent().getStringExtra("contact"));

        venue.setText("Venue: " + getIntent().getStringExtra("venue"));
        address.setText("Address: " + getIntent().getStringExtra("address"));
        eircode.setText("Eircode: " +getIntent().getStringExtra("eircode"));
        area.setText("Area: " + getIntent().getStringExtra("area"));

        coordinates.setText("Coordinates: " + getIntent().getDoubleExtra("latitude", 0) + ", " + getIntent().getDoubleExtra("longitude", 0));

        capacity.setText("Capacity: " + getIntent().getStringExtra("title"));
        boolean isFreeBool = getIntent().getBooleanExtra("isFree", false);
        isFree.setText(isFreeBool ? "Free Entry" : "Paid Entry");
        accessibility.setText("Accessibility: " + getIntent().getStringExtra("accessibility"));
    }
}
