package com.example.ubiquitousproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddEvent extends AppCompatActivity {
    private EditText eventID;
    private EditText title;
    private EditText desc;
    private EditText category;
    private EditText start;
    private EditText end;
    private EditText recurrence;
    private EditText partnerID;
    private EditText partnerName;
    private EditText contactEmail;
    private EditText venue;
    private EditText address;
    private EditText eircode;
    private EditText area;
    private EditText latitude;
    private EditText longitude;
    private EditText capacity;
    private CheckBox isFree;
    private EditText accessibility;
    private Button saveButton;

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_event);

        db = FirebaseFirestore.getInstance();

        eventID = findViewById(R.id.addEventID);
        title = findViewById(R.id.addTitle);
        desc = findViewById(R.id.addDesc);
        category = findViewById(R.id.addCategory);

        start = findViewById(R.id.addStart);
        end = findViewById(R.id.addEnd);
        recurrence = findViewById(R.id.addRecurrence);

        partnerID = findViewById(R.id.addPartnerID);
        partnerName = findViewById(R.id.addPartnerName);
        contactEmail = findViewById(R.id.addContactEmail);

        venue = findViewById(R.id.addVenue);
        address = findViewById(R.id.addAddress);
        eircode = findViewById(R.id.addEircode);
        area = findViewById(R.id.addArea);

        latitude = findViewById(R.id.addLatitude);
        longitude = findViewById(R.id.addLongitude);

        capacity = findViewById(R.id.addCapacity);
        isFree = findViewById(R.id.addIsFree);
        accessibility = findViewById(R.id.addAccessibility);
        saveButton = findViewById(R.id.saveButton);

        saveButton.setOnClickListener(v -> saveEvent());
    }

    private void saveEvent(){
        String eventIDStr = eventID.getText().toString();
        String titleStr = title.getText().toString();
        String descStr = desc.getText().toString();
        String categoryStr = category.getText().toString();

        String startStr = start.getText().toString();
        String endStr = end.getText().toString();
        String recurrenceStr = recurrence.getText().toString();

        String partnerIDStr = partnerID.getText().toString();
        String partnerNameStr = partnerName.getText().toString();
        String contactEmailStr = contactEmail.getText().toString();

        String venueStr = venue.getText().toString();
        String addressStr = address.getText().toString();
        String eircodeStr = eircode.getText().toString();
        String areaStr = area.getText().toString();

        if(eventIDStr.isEmpty() || titleStr.isEmpty() || descStr.isEmpty() || categoryStr.isEmpty() || startStr.isEmpty() || endStr.isEmpty() || partnerIDStr.isEmpty() || venueStr.isEmpty()){
            Toast.makeText(this, "Title, description, category, dates and venue must be added", Toast.LENGTH_SHORT).show();
            return;
        }

        double latitudeDbl;
        double longitudeDbl;
        int capacityInt;

        try{
            latitudeDbl = Double.parseDouble(latitude.getText().toString());
            longitudeDbl = Double.parseDouble(longitude.getText().toString());
            capacityInt = Integer.parseInt(capacity.getText().toString());
        }
        catch(NumberFormatException e){
            Toast.makeText(this, "Invalid latitude, longitude or capacity", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> partner = new HashMap<>();
        partner.put("partner_id", partnerIDStr);
        partner.put("name", partnerNameStr);
        partner.put("contact_email", contactEmailStr);

        Map<String, Object> datetime = new HashMap<>();
        datetime.put("start", startStr);
        datetime.put("end", endStr);
        datetime.put("recurrence", recurrenceStr);

        Map<String, Object> coordinates = new HashMap<>();
        coordinates.put("lat", latitudeDbl);
        coordinates.put("lng", longitudeDbl);

        Map<String, Object> location = new HashMap<>();
        location.put("venue_name", venueStr);
        location.put("address", addressStr);
        location.put("eircode", eircodeStr);
        location.put("area", areaStr);
        location.put("coordinates", coordinates);

        List<String> accessibilityList = new ArrayList<>();
        String accessibilityText = accessibility.getText().toString();
        if(!accessibilityText.isEmpty()){
            String[] options = accessibilityText.split(",");

            for(String option : options){
                if(!option.trim().isEmpty()){
                    accessibilityList.add(option.trim());
                }
            }
        }

        Map<String, Object> eventData = new HashMap<>();
        eventData.put("event_id", eventIDStr);
        eventData.put("title", titleStr);
        eventData.put("description", descStr);
        eventData.put("category", categoryStr);
        eventData.put("partner_organization", partner);
        eventData.put("datetime", datetime);
        eventData.put("location", location);
        eventData.put("capacity", capacityInt);
        eventData.put("is_free", isFree.isChecked());
        eventData.put("accessibility", accessibilityList);

        saveButton.setEnabled(false);

        db.collection("events").document(eventIDStr).set(eventData).addOnSuccessListener(v -> {
            Toast.makeText(this, "Event Added", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> {
            saveButton.setEnabled(true);
            Toast.makeText(this, "Failed to add event " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }
}
