package com.example.lms.dto;
import jakarta.validation.constraints.*;
public class CourseDtos {
    public static class CreateCourse {
        @NotBlank public String title;
        @NotBlank public String slug;
        public String description;
        @NotNull public Double price;
        @NotBlank public String level;
        public String category;
    }
    public static class UpdateCourse extends CreateCourse { }
}
