package com.example.ubiquitousproject;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.*;

import java.util.ArrayList;
import java.util.List;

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
    }

    private void displayEvents(){
        List<Event> eventList = new ArrayList<>();

        eventList.add(new Event(
                "Test1 title",
                "Test1 desc",
                "1 January 2000",
                "Dublin 8",
                "Test1 Category"
        ));
        eventList.add(new Event(
                "Test2 title",
                "Test2 desc",
                "2 January 2000",
                "Dublin 9",
                "Test2 Category"
        ));
        eventList.add(new Event(
                "Test3 title",
                "Test3 desc",
                "3 January 2000",
                "Dublin 7",
                "Test3 Category"
        ));

        EventAdapter adapter = new EventAdapter(eventList);

        eventsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        eventsRecyclerView.setAdapter(adapter);
    }
}