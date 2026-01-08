package com.example.myProject.Resource;

import com.example.myProject.Models.Event;
import com.example.myProject.Models.Student;
import com.example.myProject.Service.RegistrationService;
import com.example.myProject.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final RegistrationService registrationService;


    public StudentController(StudentService studentService, RegistrationService registrationService) {
        this.studentService = studentService;
        this.registrationService = registrationService;
    }

    @GetMapping
    public List<Student> getAll() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getOne(@PathVariable int id) {
        return studentService.getStudentsById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody Student s) {
        return studentService.createStudent(s);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable int id, @RequestBody Student updated) {
        return studentService.updateStudent(id, updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/{studentId}/registrations")
    public List<Event> getRegistrationsForStudent(@PathVariable int studentId) {
        return registrationService.getEventsForStudent(studentId);
    }

}
