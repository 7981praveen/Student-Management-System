package com.training.student;
import com.training.student.controller.StudentController;
import com.training.student.entity.Student;
import com.training.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired MockMvc mvc;
    @MockitoBean StudentService service;

    @Test void listReturnsJson() throws Exception {
        when(service.getAll()).thenReturn(List.of());
        mvc.perform(get("/api/students")).andExpect(status().isOk()).andExpect(content().json("[]"));
    }

    @Test void createReturns201() throws Exception {
        Student student = new Student(); student.setId(1L); student.setFullName("Rahul");
        when(service.create(any())).thenReturn(student);
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
            .content("{\"fullName\":\"Rahul\",\"email\":\"rahul@example.com\",\"course\":\"Java\",\"age\":22}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));
    }

    @Test void invalidStudentReturns400() throws Exception {
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content("{}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").exists());
    }

    @Test void missingReturns404() throws Exception {
        when(service.getById(999L)).thenThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found."));
        mvc.perform(get("/api/students/999")).andExpect(status().isNotFound()).andExpect(jsonPath("$.message").value("Student not found."));
    }
}
