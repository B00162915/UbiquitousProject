package com.example.ubiquitousproject;

public class Event {
    private String title;
    private String desc;
    private String date;
    private String location;
    private String category;

    public Event(String title, String desc, String date, String location, String category){
        this.title = title;
        this.desc = desc;
        this.date = date;
        this.location = location;
        this.category = category;
    }

    public String getTitle(){
        return title;
    }
    public String getDesc(){
        return desc;
    }
    public String getDate(){
        return date;
    }
    public String getLocation(){
        return location;
    }
    public String getCategory(){
        return category;
    }

}
