package com.training.student.service;
import com.training.student.dto.StudentRequest;
import com.training.student.entity.Student;
import com.training.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Locale;

@Service
public class StudentService {
    private final StudentRepository repository;
    public StudentService(StudentRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Student> getAll() { return repository.findAll(Sort.by("id")); }
    @Transactional(readOnly = true)
    public Student getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + id + " not found."));
    }
    @Transactional
    public Student create(StudentRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        if (repository.existsByEmailIgnoreCase(email)) duplicate();
        Student student = new Student();
        apply(student, request, email);
        return repository.saveAndFlush(student);
    }
    @Transactional
    public Student update(Long id, StudentRequest request) {
        Student student = getById(id);
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) duplicate();
        apply(student, request, email);
        return repository.saveAndFlush(student);
    }
    @Transactional
    public void delete(Long id) { repository.delete(getById(id)); }
    private void duplicate() { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists."); }
    private void apply(Student student, StudentRequest request, String email) {
        if (request.fullName().trim().length() < 2) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must contain at least 2 characters.");
        student.setFullName(request.fullName().trim());
        student.setEmail(email);
        student.setCourse(request.course().trim());
        student.setAge(request.age());
    }
}
