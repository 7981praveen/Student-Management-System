package com.training.student.dto;
import jakarta.validation.constraints.*;

public record StudentRequest(
    @NotBlank(message = "Name is required.") @Size(min = 2, max = 100, message = "Name must contain 2–100 characters.") String fullName,
    @NotBlank(message = "Email is required.") @Email(message = "Enter a valid email.") @Size(max = 150) String email,
    @NotBlank(message = "Course is required.") @Size(max = 100) String course,
    @NotNull(message = "Age is required.") @Min(value = 16, message = "Age must be at least 16.") @Max(value = 100, message = "Age must be at most 100.") Integer age
) {}
