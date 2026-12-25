package com.training.student.service;
import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }

    public Student registerStudent(String name, String email, String course, int age) {
        Student student = validated(0, name, email, course, age);
        return repository.save(student);
    }
    public List<Student> listStudents() { return repository.findAll(); }
    public void displayStudents() { listStudents().forEach(System.out::println); }
    public Student findStudent(int id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Student " + id + " not found."));
    }
    public List<Student> searchStudents(String query) {
        String q = query.trim().toLowerCase(Locale.ROOT);
        return listStudents().stream().filter(s -> (s.getFullName() + " " + s.getEmail() + " " + s.getCourse())
                    .toLowerCase(Locale.ROOT).contains(q)).collect(Collectors.toList());
    }
    public Student updateStudent(int id, String name, String email, String course, int age) {
        findStudent(id);
        Student student = validated(id, name, email, course, age);
        repository.update(student);
        return student;
    }
    public void deleteStudent(int id) {
        if (!repository.deleteById(id)) throw new NoSuchElementException("Student " + id + " not found.");
    }
    private Student validated(int id, String name, String email, String course, int age) {
        if (name == null || name.trim().length() < 2 || name.trim().length() > 100) throw new IllegalArgumentException("Name must contain 2–100 characters.");
        if (email == null || email.trim().length() > 150 || !email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new IllegalArgumentException("Enter a valid email.");
        if (course == null || course.trim().isEmpty() || course.trim().length() > 100) throw new IllegalArgumentException("Course is required (max 100 characters).");
        if (age < 16 || age > 100) throw new IllegalArgumentException("Age must be 16–100.");
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        if (listStudents().stream().anyMatch(s -> s.getId() != id && s.getEmail().equalsIgnoreCase(normalizedEmail))) throw new IllegalArgumentException("Email already exists.");
        return new Student(id, name.trim(), normalizedEmail, course.trim(), age);
    }
}
