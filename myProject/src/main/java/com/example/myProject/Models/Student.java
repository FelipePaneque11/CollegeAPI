package com.example.myProject.Models;

public class Student {
    private String firstName;
    private String lastName;
    private String course;
    private int ID;

    public Student(String firstName, String lastName, String course, int ID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
        this.ID = ID;
    }

    public Student() {
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
