package com.example.myProject.Resource;

import com.example.myProject.Models.Event;
import com.example.myProject.Models.Student;
import com.example.myProject.Service.EventService;
import com.example.myProject.Service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller that exposes event-related endpoints.
 *
 * Supported endpoints:
 * - POST /events : create event
 * - GET /events : list events (optional filters: category, year: /events?category=Workshop&year=2026 )
 * - GET /events/{eventId} : get single event
 * - PUT /events/{eventId} : update event
 * - DELETE /events/{eventId} : delete event (also removes registrations)
 *
 * Also provides registrations sub-resource under /events/{eventId}/registrations
 */
@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;
    private final RegistrationService registrationService;

    public EventController(EventService eventService, RegistrationService registrationService) {
        this.eventService = eventService;
        this.registrationService = registrationService;
    }

    // Create a new event.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Event create(@RequestBody Event e) {
        return eventService.create(e);
    }

    // List all events with optional filtering by category and year.
    @GetMapping
    public List<Event> getAll(@RequestParam(required = false) String category, @RequestParam(required = false) Integer year) {
        return eventService.getAllFiltered(category, year);
    }

    // Get a single event by eventId.
    @GetMapping("/{eventId}")
    public Event getOne(@PathVariable String eventId) {
        return eventService.getById(eventId);
    }

    // Update an existing event by eventId.
    @PutMapping("/{eventId}")
    public Event update(@PathVariable String eventId, @RequestBody Event updated) {
        return eventService.update(eventId, updated);
    }

    // Delete an event by eventId (also removes all registrations for that event).
    @DeleteMapping("/{eventId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String eventId) {
        registrationService.removeAllForEvent(eventId);
        eventService.deleteById(eventId);
    }

    // Register a student for an event.
    @PostMapping("/{eventId}/registrations/{studentId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@PathVariable String eventId, @PathVariable int studentId) {
        registrationService.register(eventId, studentId);
    }

    // List students registered for an event.
    @GetMapping("/{eventId}/registrations")
    public List<Student> getRegistrationsForEvent(@PathVariable String eventId) {
        return registrationService.getStudentsForEvent(eventId);
    }

    // Cancel a student's registration for an event.
    @DeleteMapping("/{eventId}/registrations/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable String eventId, @PathVariable int studentId) {
        registrationService.cancel(eventId, studentId);
    }
}
