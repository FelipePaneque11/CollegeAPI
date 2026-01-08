package com.example.myProject.Service;

import com.example.myProject.Exception.NotFoundException;
import com.example.myProject.Models.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//Service that manages students in memory.
@Service
public class StudentService {
    //in-memory list
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1; //ensures unique IDs

    public StudentService() {
        students.add(new Student("Felipe", "Paneque", "Cybersecurity", nextId++));
        students.add(new Student("Stefany", "Junges", "Software Engineering", nextId++));
        students.add(new Student("Ana", "Silva", "Information Systems", nextId++));
        students.add(new Student("Bruno", "Oliveira", "Software Engineering", nextId++));
        students.add(new Student("Carla", "Souza", "Computer Science", nextId++));
        students.add(new Student("Daniel", "Costa", "Information Technology", nextId++));
        students.add(new Student("Eduardo", "Almeida", "Cybersecurity", nextId++));
        students.add(new Student("Fernanda", "Melo", "Data Science", nextId++));
        students.add(new Student("Gabriela", "Ribeiro", "Artificial Intelligence", nextId++));
        students.add(new Student("Hugo", "Fernandes", "Network Engineering", nextId++));
    }

    // Return all students.
    public List<Student> getAllStudents(){
        return students;
    }

    // Get a single student by numeric id.
    public Student getStudentsById(int id){
        //filter by ID
        for (Student s : students) {
            if (s.getID() == id) {
                return s;
            }
        }
        //error message if not found
        throw new NotFoundException("Student with ID " + id + " not found");
    }

    // Create a new student.
    public Student createStudent(Student s){
        //validate input
        if(s == null){
            throw new IllegalArgumentException("Student body is required");
        }

        //assign unique ID
        s.setID(nextId++);
        students.add(s);
        System.out.println("create a new student successfully");
        return s;
    }

    // Update an existing student by id.
    public Student updateStudent(int id, Student updated){
        Student existing = getStudentsById(id); //throws NotFoundException 404 if not found
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setCourse(updated.getCourse());
        return existing;
    }

    // Delete a student by id.
    public void deleteStudent(int id){
        Student existing = getStudentsById(id);
        students.remove(existing);
    }

    // Check if a student exists by id.
    public boolean exists(String id) {
        return students.contains(id);
    }
}
