package com.training.student.model;

public class Student {
    private int id;
    private String fullName;
    private String email;
    private String course;
    private int age;

    public Student(int id, String fullName, String email, String course, int age) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Student copy() { return new Student(id, fullName, email, course, age); }
    @Override public String toString() {
        return id + " | " + fullName + " | " + email + " | " + course + " | " + age;
    }
}
