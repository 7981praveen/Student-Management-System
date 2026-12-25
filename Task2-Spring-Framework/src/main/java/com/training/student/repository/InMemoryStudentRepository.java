package com.training.student.repository;
import com.training.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    @Override public Student save(Student student) {
        Student copy = student.copy();
        copy.setId(nextId++);
        students.add(copy);
        return copy.copy();
    }
    @Override public List<Student> findAll() {
        return students.stream().map(Student::copy).collect(Collectors.toList());
    }
    @Override public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().map(Student::copy);
    }
    @Override public boolean update(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student.copy());
                return true;
            }
        }
        return false;
    }
    @Override public boolean deleteById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
