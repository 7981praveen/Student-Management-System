package com.training.student;
import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    @Test void springInjectsRepositoryAndCrudWorks() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService service = context.getBean(StudentService.class);
            Student a = service.registerStudent("Rahul", "a@example.com", "Java", 22);
            Student b = service.registerStudent("Priya", "b@example.com", "Python", 23);
            assertEquals(2, service.listStudents().size());
            assertEquals(a.getId(), service.searchStudents("java").get(0).getId());
            service.updateStudent(a.getId(), "Rahul", "a@example.com", "Angular", 22);
            assertEquals("Angular", service.findStudent(a.getId()).getCourse());
            assertEquals("Python", service.findStudent(b.getId()).getCourse());
            assertThrows(IllegalArgumentException.class, () -> service.registerStudent("Other", "A@example.com", "Java", 21));
            assertThrows(IllegalArgumentException.class, () -> service.registerStudent("X", "bad", "", 10));
            service.deleteStudent(b.getId());
            assertThrows(NoSuchElementException.class, () -> service.findStudent(b.getId()));
            assertEquals(1, service.listStudents().size());
        }
    }
}
