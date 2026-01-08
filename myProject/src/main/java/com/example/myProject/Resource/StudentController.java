package com.example.myProject.Resource;

import com.example.myProject.Models.Event;
import com.example.myProject.Models.Student;
import com.example.myProject.Service.RegistrationService;
import com.example.myProject.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST controller exposing student-related endpoints.
 *
 * Endpoints:
 * - GET /students
 * - GET /students/{id}
 * - POST /students
 * - PUT /students/{id}
 * - DELETE /students/{id}
 * - GET /students/{studentId}/registrations
 */

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final RegistrationService registrationService;


    public StudentController(StudentService studentService, RegistrationService registrationService) {
        this.studentService = studentService;
        this.registrationService = registrationService;
    }

    // Get all students.
    @GetMapping
    public List<Student> getAll() {
        return studentService.getAllStudents();
    }

    // Get a single student by id.
    @GetMapping("/{id}")
    public Student getOne(@PathVariable int id) {
        return studentService.getStudentsById(id);
    }

    // Create a new student.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody Student s) {
        return studentService.createStudent(s);
    }

    // Update an existing student by id.
    @PutMapping("/{id}")
    public Student update(@PathVariable int id, @RequestBody Student updated) {
        return studentService.updateStudent(id, updated);
    }

    // Delete a student by id.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        registrationService.removeAllForStudent(id);
        studentService.deleteStudent(id);
    }

    // List events a student is registered for.
    @GetMapping("/{studentId}/registrations")
    public List<Event> getRegistrationsForStudent(@PathVariable int studentId) {
        return registrationService.getEventsForStudent(studentId);
    }

}
