package com.example.ubiquitousproject;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EditEvent extends AppCompatActivity {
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
    private Button deleteButton;

    private FirebaseFirestore db;
    private String oldEventID;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_event);

        db = FirebaseFirestore.getInstance();

        eventID = findViewById(R.id.editEventID);
        title = findViewById(R.id.editTitle);
        desc = findViewById(R.id.editDesc);
        category = findViewById(R.id.editCategory);

        start = findViewById(R.id.editStart);
        end = findViewById(R.id.editEnd);
        recurrence = findViewById(R.id.editRecurrence);

        partnerID = findViewById(R.id.editPartnerID);
        partnerName = findViewById(R.id.editPartnerName);
        contactEmail = findViewById(R.id.editContactEmail);

        venue = findViewById(R.id.editVenue);
        address = findViewById(R.id.editAddress);
        eircode = findViewById(R.id.editEircode);
        area = findViewById(R.id.editArea);

        latitude = findViewById(R.id.editLatitude);
        longitude = findViewById(R.id.editLongitude);

        capacity = findViewById(R.id.editCapacity);
        isFree = findViewById(R.id.editIsFree);
        accessibility = findViewById(R.id.editAccessibility);

        saveButton = findViewById(R.id.saveButton);
        deleteButton = findViewById(R.id.deleteButton);

        oldEventID = getIntent().getStringExtra("eventID");

        if(oldEventID == null || oldEventID.isEmpty()){
            Toast.makeText(this, "No event selected", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        saveButton.setOnClickListener(v -> editEvent());
        deleteButton.setOnClickListener(v -> confirmDelete());

        loadEvents();
    }

    private void loadEvents(){
        db.collection("events").document(oldEventID).get().addOnSuccessListener(documentSnapshot -> {
            if(!documentSnapshot.exists()){
                Toast.makeText(this, "Event not found", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            eventID.setText(oldEventID);
            title.setText(documentSnapshot.getString("title"));
            desc.setText(documentSnapshot.getString("description"));
            category.setText(documentSnapshot.getString("category"));

            Map<String, Object> datetime = (Map<String, Object>) documentSnapshot.get("datetime");
            if(datetime != null){
                start.setText(String.valueOf(datetime.get("start")));
                end.setText(String.valueOf(datetime.get("end")));
                recurrence.setText(String.valueOf(datetime.get("recurrence")));
            }

            Map<String, Object> partner = (Map<String, Object>) documentSnapshot.get("partner_organization");
            if(partner != null){
                partnerID.setText(String.valueOf(partner.get("partner_id")));
                partnerName.setText(String.valueOf(partner.get("name")));
                contactEmail.setText(String.valueOf(partner.get("contact_email")));
            }

            Map<String, Object> location = (Map<String, Object>) documentSnapshot.get("location");
            if(location != null) {
                venue.setText(String.valueOf(location.get("venue")));
                address.setText(String.valueOf(location.get("address")));
                eircode.setText(String.valueOf(location.get("eircode")));
                area.setText(String.valueOf(location.get("area")));

                Map<String, Object> coordinates = (Map<String, Object>) location.get("coordinates");
                if (coordinates != null) {
                    latitude.setText(String.valueOf(coordinates.get("lat")));
                    longitude.setText(String.valueOf(coordinates.get("lng")));
                }
            }

            Object capacityInt = documentSnapshot.get("capacity");
            if(capacityInt != null){
                capacity.setText(String.valueOf(capacityInt));
            }

            isFree.setChecked(Boolean.TRUE.equals(documentSnapshot.get("isFree")));

            List<String> accessibilityList = (List<String>) documentSnapshot.get("accessibility");
            if(accessibilityList != null){
                accessibility.setText(String.join(", ", accessibilityList));
            }
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Failed to laod event " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }

    private void editEvent(){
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

    private void confirmDelete(){
        new AlertDialog.Builder(this)
                .setTitle("Delete Event")
                .setMessage("Are you sure you want to delete this event")
                .setPositiveButton("Delete", ((dialog, which) -> deleteEvent()))
                .setNegativeButton("Cancel", ((dialog, which) -> dialog.dismiss()))
                .show();
    }

    private void deleteEvent(){
        deleteButton.setEnabled(false);

        db.collection("events").document(oldEventID).delete().addOnSuccessListener(v -> {
            Toast.makeText(this, "Event Deleted", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> {
            deleteButton.setEnabled(true);
            Toast.makeText(this, "Failed to delete event " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }
}
