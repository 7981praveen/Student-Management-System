package com.training.student;
import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService service = context.getBean(StudentService.class);
            Student first = service.registerStudent("Rahul Sharma", "rahul@example.com", "Java", 22);
            Student second = service.registerStudent("Priya Rao", "priya@example.com", "Python", 21);
            service.registerStudent("Arun Kumar", "arun@example.com", "Angular", 23);
            System.out.println("REGISTERED 3 STUDENTS");
            service.displayStudents();
            System.out.println("\nSEARCH: " + service.findStudent(first.getId()));
            try { service.findStudent(999); } catch (NoSuchElementException e) { System.out.println(e.getMessage()); }
            service.updateStudent(first.getId(), first.getFullName(), first.getEmail(), "Spring Boot", first.getAge());
            System.out.println("\nUPDATED: " + service.findStudent(first.getId()));
            service.deleteStudent(second.getId());
            System.out.println("\nAFTER DELETION");
            service.displayStudents();
            try { service.registerStudent("", "invalid", "", 10); }
            catch (IllegalArgumentException e) { System.out.println("\nVALIDATION: " + e.getMessage()); }
        }
    }
}
