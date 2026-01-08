package com.example.myProject.Service;

import com.example.myProject.Exception.NotFoundException;
import com.example.myProject.Models.Event;
import com.example.myProject.Exception.ConflictException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EventService {
    private final Map<String, Event> events = new HashMap<>();

    public EventService() {
        events.put("E1", new Event("E1", "Java Workshop", "2026-03-10", "An in-depth Java programming workshop.", "Room 9", "Workshop"));
        events.put("E2", new Event("E2", "Tech Talk: AI", "2026-04-15", "A talk on the latest trends in AI.", "Auditorium", "Talk"));
    }

    public Event create(Event e){
        if(e == null || e.getEventId() == null){
            throw new ConflictException("EventID is required");
        }
        if(events.containsKey(e.getEventId())){
            throw new ConflictException("Event with ID " + e.getEventId() + " already exists");
        }
        events.put(e.getEventId(), e);
        return e;
    }

    public List<Event> getAllFiltered(String category, Integer year) {
        //Create an empty list to store results
        List<Event> result = new ArrayList<>();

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


    public Event getById(String id){
        Event e = events.get(id);
        if(e == null){
            throw new NotFoundException("Event with ID " + id + " not found");
        }
        return e;
    }

    public Event update(String id, Event updated){
        Event existing = getById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setDate(updated.getDate());
        existing.setLocation(updated.getLocation());
        return existing;
    }

    public void deleteById(String id){
        if(!events.containsKey(id)){
            throw new NotFoundException("Event with ID " + id + " not found");
        }
        events.remove(id);
    }

    public boolean exists(String id){
        return events.containsKey(id);
    }
}
