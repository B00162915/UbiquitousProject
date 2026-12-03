package com.example.ubiquitousproject;

import java.util.List;

public class Event {
    private String eventID;
    private String title;
    private String desc;
    private String category;

    private String partnerID;
    private String partnerName;
    private String contactEmail;

    private String start;
    private String end;
    private String recurrence;

    private String venueName;
    private String address;
    private String eircode;
    private String area;

    private double latitude;
    private double longitude;

    private int capacity;
    private boolean isFree;
    private List<String> accessibility;


    public Event(String eventID, String title, String desc, String category,
                 String partnerID, String partnerName, String contactEmail,
                 String start, String end, String recurrence, String venueName,
                 String address, String eircode, String area, double latitude,
                 double longitude, int capacity, boolean isFree, List<String> accessibility){

        this.eventID = eventID;
        this.title = title;
        this.desc = desc;
        this.category = category;

        this.partnerID = partnerID;
        this.partnerName = partnerName;
        this.contactEmail = contactEmail;

        this.start = start;
        this.end = end;
        this.recurrence = recurrence;

        this.venueName = venueName;
        this.address = address;
        this.eircode = eircode;
        this.area = area;

        this.latitude = latitude;
        this.longitude = longitude;

        this.capacity = capacity;
        this.isFree = isFree;
        this.accessibility = accessibility;
    }

    public String getEventID(){
        return eventID;
    }
    public String getTitle(){
        return title;
    }
    public String getDesc(){
        return desc;
    }
    public String getCategory(){
        return category;
    }

    public String getPartnerID(){
        return partnerID;
    }
    public String getPartnerName(){
        return partnerName;
    }
    public String getContactEmail(){
        return contactEmail;
    }

    public String getStart(){
        return start;
    }
    public String getEnd(){
        return end;
    }
    public String getRecurrence(){
        return recurrence;
    }

    public String getVenueName(){
        return venueName;
    }
    public String getAddress(){
        return address;
    }
    public String getEircode(){
        return eircode;
    }
    public String getArea(){
        return area;
    }

    public double getLatitude(){
        return latitude;
    }
    public double getLongitude(){
        return longitude;
    }

    public int getCapacity(){
        return capacity;
    }
    public boolean isFree(){
        return isFree;
    }
    public List<String> getAccessibility(){
        return accessibility;
    }
}
