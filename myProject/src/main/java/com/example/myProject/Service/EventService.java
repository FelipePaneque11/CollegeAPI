package com.example.myProject.Service;

import com.example.myProject.Exception.NotFoundException;
import com.example.myProject.Models.Event;
import com.example.myProject.Exception.ConflictException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.*;
import java.util.stream.Collectors;

// Service that manages events in an in-memory store.
@Service
public class EventService {
    private final Map<String, Event> events = new HashMap<>();

    // Initialize with some sample events
    public EventService() {
        events.put("E1", new Event("E1", "Java Workshop", "2026-03-10", "An in-depth Java programming workshop.", "Room 9", "Workshop"));
        events.put("E2", new Event("E2", "Tech Talk: AI", "2026-04-15", "A talk on the latest trends in AI.", "Auditorium", "Talk"));
        events.put("E3", new Event("E3", "Networking Social", "2026-05-20", "An opportunity to network with peers.", "Cafeteria", "Social"));
        events.put("E4", new Event("E4", "Web Development Workshop", "2025-11-05", "Learn the basics of web development.", "Room 12", "Workshop"));
        events.put("E5", new Event("E5", "Tech Talk: Cybersecurity", "2025-12-10", "Insights into modern cybersecurity challenges.", "Auditorium", "Talk"));
        events.put("E6", new Event("E6", "Holiday Social", "2025-12-20", "Celebrate the holidays with colleagues.", "Cafeteria", "Social"));
        events.put("E7", new Event("E7", "Data Science Workshop", "2026-01-15", "An introduction to data science concepts.", "Room 7", "Workshop"));
        events.put("E8", new Event("E8", "Tech Talk: Cloud Computing", "2026-02-20", "Exploring cloud computing technologies.", "Auditorium", "Talk"));
    }

    // Create a new event.
    public Event create(Event e){
        // Validate input
        if(e == null || e.getEventId() == null){
            throw new ConflictException("EventID is required");
        }
        // Check for duplicate ID
        if(events.containsKey(e.getEventId())){
            throw new ConflictException("Event with ID " + e.getEventId() + " already exists");
        }
        // Store the event
        events.put(e.getEventId(), e);
        return e;
    }

    // Get all events with optional filtering by category and year.
    public List<Event> getAllFiltered(String category, Integer year) {
        //Create an empty list to store results
        List<Event> result = new ArrayList<>();

        //Iterate through all events
        for (Event e : events.values()) {
            // filter by category (if provided)
            if (category != null) {
                //If a category filter exists and doesn’t match → skip
                if (e.getCategory() == null || !category.equalsIgnoreCase(e.getCategory())) {
                    continue; // skip this event
                }
            }

            // filter by year (if provided)
            if (year != null) {
                if (e.getDate() == null || !e.getDate().startsWith(year.toString())) {
                    continue; // skip this event
                }
            }
            // if all checks passed, add to result
            result.add(e);
        }
        return result;
    }

    // Get a single event by ID.
    public Event getById(String id){
        //lookup event
        Event e = events.get(id);
        //if not found, throw 404
        if(e == null){
            throw new NotFoundException("Event with ID " + id + " not found");
        }
        return e;
    }

    // Update an existing event.
    public Event update(String id, Event updated){
        //ensure event exists (throws 404 if not)
        Event existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setDate(updated.getDate());
        existing.setLocation(updated.getLocation());
        return existing;
    }

    // Delete an event by ID.
    public void deleteById(String id){
        //ensure event exists
        if(!events.containsKey(id)){
            throw new NotFoundException("Event with ID " + id + " not found");
        }
        events.remove(id);
    }

    // Check if an event exists by ID.
    public boolean exists(String id){
        return events.containsKey(id);
    }
}
