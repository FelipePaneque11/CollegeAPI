package com.example.myProject.Service;

import com.example.myProject.Models.Event;
import com.example.myProject.Models.Student;
import com.example.myProject.Exception.ConflictException;
import com.example.myProject.Exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service that manages registrations between students and events.
 * Two in-memory indexes are kept:
 * - eventToStudents: map from eventId -> set of studentIds
 * - studentToEvents: map from studentId -> set of eventIds
 * The service validates existence via StudentService and EventService and throws
 */
@Service
public class RegistrationService {

    // eventId -> set of studentIds
    // Maps event IDs to sets of student IDs registered for those events
    private final Map<String, Set<Integer>> eventToStudents = new HashMap<>();

    // studentId -> set of eventIds
    // Maps student IDs to sets of event IDs they are registered for
    private final Map<Integer, Set<String>> studentToEvents = new HashMap<>();

    private final StudentService studentService;
    private final EventService eventService;

    public RegistrationService(StudentService studentService, EventService eventService) {
        this.studentService = studentService;
        this.eventService = eventService;
    }

    // Register a student for an event.
    public void register(String eventId, int studentId) {
        // validate existence (throws 404)
        eventService.getById(eventId);
        studentService.getStudentsById(studentId);

        //get or create the set of students for this event
        Set<Integer> students = eventToStudents.get(eventId);
        //if no set exists, create one
        if (students == null) {
            students = new HashSet<>();
            eventToStudents.put(eventId, students);
        }

        // prevent duplicates (409)
        if (!students.add(studentId)) {
            throw new ConflictException("Student " + studentId + " is already registered for event " + eventId);
        }

        //add students to event
        students.add(studentId);

        //get or create the set of events for this student
        Set<String> events = studentToEvents.get(studentId);
        //if no set exists, create one
        if(events == null){
            events = new HashSet<>();
            studentToEvents.put(studentId, events);
        }
        events.add(eventId);
    }

    // List students registered for an event.
    public List<Student> getStudentsForEvent(String eventId) {
        // validate event exists (throws 404)
        eventService.getById(eventId);
        //fetch student IDs
        List<Student> result = new ArrayList<>();
        //get set of student IDs for this event
        Set<Integer> studentsIds = eventToStudents.get(eventId);

        //if no student is registered, return empty list
        if(studentsIds == null){
            return result;
        }

        //Loop through student IDs and fetch full Student objects
        for(Integer studentId : studentsIds){
            Student s = studentService.getStudentsById(studentId);
            result.add(s);
        }

        return result;
    }

   // List events a student is registered for.
    public List<Event> getEventsForStudent(int studentId) {
        // validate student exists (throws 404)
        studentService.getStudentsById(studentId);

        //fetch event IDs
        List<Event> result = new ArrayList<>();
        //get set of event IDs for this student
        Set<String> eventIds = studentToEvents.get(studentId);

        //if student has no registration, return empty list
        if(eventIds == null){
            return result;
        }

        //Loop through event IDs and fetch full Event objects
        for(String eventId : eventIds){
            Event e = eventService.getById(eventId);
            result.add(e);
        }
        return result;
    }

   // Cancel a student's registration for an event.
    public void cancel(String eventId, int studentId) {
        // validate existence
        eventService.getById(eventId);
        studentService.getStudentsById(studentId);

        //remove student from event
        Set<Integer> students = eventToStudents.get(eventId);
        if (students == null || !students.remove(studentId)) {
            throw new NotFoundException("Registration not found for student " + studentId + " in event " + eventId);
        }

        //remove event from student
        Set<String> events = studentToEvents.get(studentId);
        if (events != null) {
            events.remove(eventId);
        }
    }

    // Cascade cleanup: remove all registrations for a student.
    public void removeAllForStudent(int studentId) {
        Set<String> events = studentToEvents.remove(studentId);
        if (events == null) return;

        //remove student from all events
        for (String eventId : events) {
            Set<Integer> students = eventToStudents.get(eventId);
            if (students != null) {
                students.remove(studentId);
                if (students.isEmpty()) {
                    eventToStudents.remove(eventId);
                }
            }
        }
    }

    // Cascade cleanup: remove all registrations for an event.
    public void removeAllForEvent(String eventId) {
        Set<Integer> students = eventToStudents.remove(eventId);
        if (students == null) return;

        //remove event from all students
        for (Integer studentId : students) {
            Set<String> events = studentToEvents.get(studentId);
            if (events != null) {
                events.remove(eventId);
                if (events.isEmpty()) {
                    studentToEvents.remove(studentId);
                }
            }
        }
    }
}
