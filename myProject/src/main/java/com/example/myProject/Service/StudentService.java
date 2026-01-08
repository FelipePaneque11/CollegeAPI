package com.example.myProject.Service;

import com.example.myProject.Exception.NotFoundException;
import com.example.myProject.Models.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    //in-memory list
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1; //ensures unique IDs

    public StudentService() {
        students.add(new Student("Felipe", "Paneque", "Computer science", nextId++));
        students.add(new Student("Stefany", "Junges", "Computer Science", nextId++));
    }

    public List<Student> getAllStudents(){
        return students;
    }

    public Student getStudentsById(int id){
        //filter by ID
        for (Student s : students) {
            if (s.getID() == id) {
                return s;
            }
        }
        throw new NotFoundException("Student with ID " + id + " not found");
    }

    public Student createStudent(Student s){
        if(s == null){
            throw new IllegalArgumentException("Student body is required");
        }

        s.setID(nextId++);
        students.add(s);
        System.out.println("create a new student successfully");
        return s;
    }

    public Student updateStudent(int id, Student updated){
        Student existing = getStudentsById(id); //throws NotFoundException 404 if not found
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setCourse(updated.getCourse());
        return existing;
    }

    public void deleteStudent(int id){
        Student existing = getStudentsById(id);
        students.remove(existing);
    }

    public boolean exists(String id) {
        return students.contains(id);
    }
}

