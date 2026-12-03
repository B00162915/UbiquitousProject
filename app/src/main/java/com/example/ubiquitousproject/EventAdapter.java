package com.example.ubiquitousproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {
    private List<Event> eventList;
    public EventAdapter(List<Event> eventList){
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.event_item, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position){
        Event event = eventList.get(position);

        holder.title.setText(event.getTitle());
        holder.category.setText(event.getCategory());
        holder.desc.setText(event.getDesc());
        holder.date.setText(event.getStart());
        holder.location.setText(event.getVenueName());
    }

    @Override
    public int getItemCount(){
        return eventList.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder{
        TextView title;
        TextView category;
        TextView desc;
        TextView date;
        TextView location;

        public EventViewHolder(@NonNull View itemView){
            super(itemView);

            title = itemView.findViewById(R.id.eventTitle);
            category = itemView.findViewById(R.id.eventCategory);
            desc = itemView.findViewById(R.id.eventDesc);
            date = itemView.findViewById(R.id.eventDate);
            location = itemView.findViewById(R.id.eventLocation);
        }

    }
}
