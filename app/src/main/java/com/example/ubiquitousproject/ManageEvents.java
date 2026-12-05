package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ManageEvents extends AppCompatActivity {
    private FirebaseFirestore db;
    private RecyclerView eventsRecyclerView;
    private Button addEventButton;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_events);

        db = FirebaseFirestore.getInstance();

        addEventButton = findViewById(R.id.addEventButton);
        addEventButton.setOnClickListener(v -> {
            Intent intent = new Intent(ManageEvents.this, AddEvent.class);
            startActivity(intent);
        });
        eventsRecyclerView = findViewById(R.id.manageEventsRecyclerView);
        eventsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadEvents();
    }

    private void loadEvents(){
        db.collection("events").get().addOnSuccessListener(querySnapshot -> {
            List<Event> eventList = new ArrayList<>();

            for(QueryDocumentSnapshot document : querySnapshot){
                try{
                    Map<String, Object> eventData = document.getData();

                    String eventID = document.getId();
                    String title = getStringValue(eventData, "title");
                    String desc = getStringValue(eventData, "description");
                    String category = getStringValue(eventData, "category");

                    Map<String, Object> partner = (Map<String, Object>) eventData.get("partner_organization");
                    String partnerID = getStringValue(partner, "partner_id");
                    String partnerName = getStringValue(partner, "name");
                    String contactEmail = getStringValue(partner, "contact_email");

                    Map<String, Object> dateTime = (Map<String, Object>) eventData.get("datetime");
                    String start = getStringValue(dateTime, "start");
                    String end = getStringValue(dateTime, "end");
                    String recurrence = getStringValue(dateTime, "recurrence");

                    Map<String, Object> location = (Map<String, Object>) eventData.get("location");
                    String venueName = getStringValue(location, "venue_name");
                    String address = getStringValue(location, "address");
                    String eircode = getStringValue(location, "eircode");
                    String area = getStringValue(location, "area");

                    Map<String, Object> coordinates = (Map<String, Object>) location.get("coordinates");
                    double latitude = getNumberValue(coordinates, "lat").doubleValue();
                    double longitude = getNumberValue(coordinates, "lng").doubleValue();

                    int capacity = getNumberValue(eventData, "capacity").intValue();
                    boolean isFree = Boolean.TRUE.equals(eventData.get("is_free"));

                    List<String> accessibility = new ArrayList<>();
                    Object accessiblityData = eventData.get("accessibility");
                    if(accessiblityData instanceof List<?>){
                        for(Object item : (List<?>) accessiblityData){
                            accessibility.add(String.valueOf(item));
                        }
                    }

                    Event event = new Event(eventID, title, desc, category,
                            partnerID, partnerName, contactEmail,
                            start, end, recurrence,
                            venueName, address, eircode, area,
                            latitude, longitude, capacity, isFree, accessibility);

                    eventList.add(event);
                }
                catch(Exception e){
                    Log.e("Event loading", "Error getting event " + document.getId(), e);
                }
            }

            EventAdapter adapter = new EventAdapter(eventList, ManageEvents.this, true);
            eventsRecyclerView.setAdapter(adapter);

            Toast.makeText(this, eventList.size() + "events loaded", Toast.LENGTH_SHORT).show();
        }).addOnFailureListener(e -> {
            Log.e("Event loading", "Error", e);
            Toast.makeText(this, "Couldnt load event", Toast.LENGTH_SHORT).show();
        });
    }

    private String getStringValue(Map<String, Object> data, String key) {
        if (data == null || data.get(key) == null) {
            return "";
        }
        return String.valueOf(data.get(key));
    }

    private Number getNumberValue(Map<String, Object> data, String key){
        if(data == null || !(data.get(key) instanceof Number)){
            return 0;
        }
        return (Number) data.get(key);
    }
}
