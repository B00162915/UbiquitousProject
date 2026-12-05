package com.example.ubiquitousproject;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {
    private List<Event> eventList;
    private Context context;
    private boolean isAdmin;
    public EventAdapter(List<Event> eventList, Context context, boolean isAdmin){
        this.eventList = eventList;
        this.context = context;
        this.isAdmin = isAdmin;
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

        holder.itemView.setOnClickListener(v -> {
            if(isAdmin){
                Intent intent = new Intent(context, EditEvent.class);
                intent.putExtra("eventID", event.getEventID());
                context.startActivity(intent);
            }
            else {
                Intent intent = new Intent(context, EventInfo.class);

                intent.putExtra("title", event.getTitle());
                intent.putExtra("category", event.getCategory());
                intent.putExtra("desc", event.getDesc());

                intent.putExtra("start", event.getStart());
                intent.putExtra("end", event.getEnd());
                intent.putExtra("recurrence", event.getRecurrence());

                intent.putExtra("partner", event.getPartnerName());
                intent.putExtra("contact", event.getContactEmail());

                intent.putExtra("venue", event.getVenueName());
                intent.putExtra("address", event.getAddress());
                intent.putExtra("eircode", event.getEircode());
                intent.putExtra("area", event.getArea());

                intent.putExtra("latitude", event.getLatitude());
                intent.putExtra("longitude", event.getLongitude());

                intent.putExtra("capacity", event.getCapacity());
                intent.putExtra("isFree", event.isFree());
                intent.putExtra("accessibility", event.getAccessibility() == null ? "" : String.join(", ", event.getAccessibility()));

                context.startActivity(intent);
            }
        });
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
