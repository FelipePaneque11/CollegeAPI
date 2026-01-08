package com.example.myProject.Models;

public class Event {
    private String eventId;
    private String title;
    private String date;
    private String description;
    private String location;
    private String category; // "Talk", "Workshop", "Social"


    public Event(String eventId, String title, String date, String description, String location, String category) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.description = description;
        this.location = location;
        this.category = category;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}


