package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.widget.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.DosFileAttributes;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText searchbar;
    private Button searchButton;
    private RecyclerView eventsRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchbar = findViewById(R.id.searchbar);
        searchButton = findViewById(R.id.searchButton);
        eventsRecyclerView = findViewById(R.id.eventsRecyclerView);

        searchButton.setOnClickListener(v -> {
            String searchText = searchbar.getText().toString();
            if(searchText.isEmpty()){
                Toast.makeText(this, "Enter text to search", Toast.LENGTH_SHORT).show();
            }
            else{
                Toast.makeText(this, searchText, Toast.LENGTH_SHORT).show();
            }
        });

        displayEvents();

        startActivity(new Intent(MainActivity.this, Login.class));
    }

    private void displayEvents(){
        List<Event> eventList = loadEvents();

        EventAdapter adapter = new EventAdapter(eventList);

        eventsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        eventsRecyclerView.setAdapter(adapter);
    }

    private List<Event> loadEvents(){
        List<Event> eventList = new ArrayList<>();

        try {

            InputStream inputStream = getAssets().open("community_events.json");

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));

            StringBuilder jsonText = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                jsonText.append(line);
            }
            reader.close();

            JSONArray jsonArray = new JSONArray(jsonText.toString());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject eventObject = jsonArray.getJSONObject(i);

                String title = eventObject.optString("title");
                String desc = eventObject.optString("desc");
                String category = eventObject.optString("category");
                JSONObject datetime = eventObject.getJSONObject("datetime");
                String date = formatDate(datetime.optString("start"));
                JSONObject location = eventObject.getJSONObject("location");
                String venue = location.optString("venueName");

                Event event = new Event(title, desc, date, venue, category);

                eventList.add(event);
            }
        }
        catch(Exception e){
            Log.e("Event loading", "Error reading json", e);

            Toast.makeText(this, "Couldnt load events", Toast.LENGTH_SHORT).show();
        }

        return eventList;
    }

    private String formatDate(String dateString){
        try {
            String dateString1 = dateString.substring(0, 10);
            SimpleDateFormat simpleDateFormatInput = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat simpleDateFormatOutput = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            Date date = simpleDateFormatInput.parse(dateString1);

            if (date != null) {
                return simpleDateFormatOutput.format(date);
            }
        } catch (Exception e) {
            Log.e("Event loading", "Couldnt format date", e);
        }

        return dateString;
    }
}